package kz.iqadam.premium_glasses_backend.application.service;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.UUID;
import kz.iqadam.premium_glasses_backend.application.dto.AuthResponse;
import kz.iqadam.premium_glasses_backend.application.dto.LoginRequest;
import kz.iqadam.premium_glasses_backend.application.dto.PasswordForgotRequest;
import kz.iqadam.premium_glasses_backend.application.dto.PasswordResetRequest;
import kz.iqadam.premium_glasses_backend.application.dto.RegisterRequest;
import kz.iqadam.premium_glasses_backend.application.dto.TokenRefreshRequest;
import kz.iqadam.premium_glasses_backend.application.usecase.AuthUseCase;
import kz.iqadam.premium_glasses_backend.domain.model.AccountStatus;
import kz.iqadam.premium_glasses_backend.domain.model.User;
import kz.iqadam.premium_glasses_backend.domain.model.UserRole;
import kz.iqadam.premium_glasses_backend.domain.repository.PasswordResetTokenRepository;
import kz.iqadam.premium_glasses_backend.domain.repository.RefreshTokenRepository;
import kz.iqadam.premium_glasses_backend.domain.repository.UserRepository;
import kz.iqadam.premium_glasses_backend.domain.repository.VerificationTokenRepository;
import kz.iqadam.premium_glasses_backend.domain.service.EmailSender;
import kz.iqadam.premium_glasses_backend.domain.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthApplicationService implements AuthUseCase {
    private final UserRepository userRepository;
    private final VerificationTokenRepository verificationTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final EmailSender emailSender;
    private final PasswordEncoder passwordEncoder;
    private final Clock clock;

    @Override
    public void register(RegisterRequest request) {
        String email = request.email().toLowerCase();
        userRepository.findByEmail(email).ifPresent(user -> {
            throw AuthException.emailAlreadyInUse();
        });

        OffsetDateTime now = OffsetDateTime.now(clock);
        User user = User.builder()
            .id(UUID.randomUUID())
            .email(email)
            .passwordHash(passwordEncoder.encode(request.password()))
            .firstName(request.firstName())
            .lastName(request.lastName())
            .emailVerified(false)
            .accountStatus(AccountStatus.PENDING_VERIFICATION)
            .role(UserRole.USER)
            .createdAt(now)
            .updatedAt(now)
            .build();

        User created = userRepository.save(user);
        String token = verificationTokenRepository.create(created.getId(), now.plusDays(1));
        emailSender.sendVerificationEmail(created.getEmail(), token);
    }

    @Override
    public void verifyEmail(String token) {
        UUID userId = verificationTokenRepository.consumeValid(token, OffsetDateTime.now(clock))
            .orElseThrow(AuthException::invalidVerificationToken);

        User user = userRepository.findById(userId)
            .orElseThrow(AuthException::userNotFound);

        userRepository.save(user.toBuilder()
            .emailVerified(true)
            .accountStatus(AccountStatus.ACTIVE)
            .updatedAt(OffsetDateTime.now(clock))
            .build());
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email().toLowerCase())
            .orElseThrow(AuthException::invalidCredentials);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw AuthException.invalidCredentials();
        }
        if (!user.isEmailVerified()) {
            throw AuthException.emailNotVerified();
        }
        if (user.getAccountStatus() == AccountStatus.FROZEN) {
            throw AuthException.accountFrozen();
        }

        String accessToken = jwtService.generateAccessToken(user.getId(), user.getEmail());
        String refreshToken = refreshTokenRepository.create(user.getId(), OffsetDateTime.now(clock).plusDays(30));
        return AuthResponse.of(accessToken, refreshToken, user.getRole().name());
    }

    @Override
    public AuthResponse refresh(TokenRefreshRequest request) {
        UUID userId = refreshTokenRepository.consumeValid(request.refreshToken(), OffsetDateTime.now(clock))
            .orElseThrow(AuthException::invalidRefreshToken);

        User user = userRepository.findById(userId)
            .orElseThrow(AuthException::userNotFound);

        if (user.getAccountStatus() == AccountStatus.FROZEN) {
            throw AuthException.accountFrozen();
        }

        String accessToken = jwtService.generateAccessToken(user.getId(), user.getEmail());
        String refreshToken = refreshTokenRepository.create(user.getId(), OffsetDateTime.now(clock).plusDays(30));
        return AuthResponse.of(accessToken, refreshToken, user.getRole().name());
    }

    @Override
    public void forgotPassword(PasswordForgotRequest request) {
        userRepository.findByEmail(request.email().toLowerCase()).ifPresent(user -> {
            String token = passwordResetTokenRepository.create(user.getId(), OffsetDateTime.now(clock).plusHours(2));
            emailSender.sendPasswordResetEmail(user.getEmail(), token);
        });
    }

    @Override
    public void resetPassword(PasswordResetRequest request) {
        UUID userId = passwordResetTokenRepository.consumeValid(request.resetToken(), OffsetDateTime.now(clock))
            .orElseThrow(AuthException::invalidResetToken);

        User user = userRepository.findById(userId)
            .orElseThrow(AuthException::userNotFound);

        userRepository.save(user.toBuilder()
            .passwordHash(passwordEncoder.encode(request.newPassword()))
            .updatedAt(OffsetDateTime.now(clock))
            .build());
    }

    @Override
    public void freezeAccount(String email) {
        User user = userRepository.findByEmail(email.toLowerCase())
            .orElseThrow(AuthException::userNotFound);

        userRepository.save(user.toBuilder()
            .accountStatus(AccountStatus.FROZEN)
            .updatedAt(OffsetDateTime.now(clock))
            .build());
    }
}
