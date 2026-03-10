package kz.iqadam.premium_glasses_backend.config;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.UUID;
import kz.iqadam.premium_glasses_backend.domain.model.AccountStatus;
import kz.iqadam.premium_glasses_backend.domain.model.User;
import kz.iqadam.premium_glasses_backend.domain.model.UserRole;
import kz.iqadam.premium_glasses_backend.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;

@Configuration
@RequiredArgsConstructor
public class AdminBootstrapConfig {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Clock clock;
    private final AdminBootstrapProperties properties;

    @Bean
    public ApplicationRunner adminBootstrapRunner() {
        return args -> {
            if (!properties.enabled() || !StringUtils.hasText(properties.password())) {
                return;
            }

            userRepository.findByEmail(properties.email().toLowerCase()).orElseGet(() -> {
                OffsetDateTime now = OffsetDateTime.now(clock);
                User admin = User.builder()
                    .id(UUID.randomUUID())
                    .email(properties.email().toLowerCase())
                    .passwordHash(passwordEncoder.encode(properties.password()))
                    .firstName("System")
                    .lastName("Admin")
                    .emailVerified(true)
                    .accountStatus(AccountStatus.ACTIVE)
                    .role(UserRole.ADMIN)
                    .createdAt(now)
                    .updatedAt(now)
                    .build();
                return userRepository.save(admin);
            });
        };
    }
}
