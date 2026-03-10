package kz.iqadam.premium_glasses_backend.application.usecase;

import kz.iqadam.premium_glasses_backend.application.dto.AuthResponse;
import kz.iqadam.premium_glasses_backend.application.dto.LoginRequest;
import kz.iqadam.premium_glasses_backend.application.dto.PasswordForgotRequest;
import kz.iqadam.premium_glasses_backend.application.dto.PasswordResetRequest;
import kz.iqadam.premium_glasses_backend.application.dto.RegisterRequest;
import kz.iqadam.premium_glasses_backend.application.dto.TokenRefreshRequest;

public interface AuthUseCase {
    void register(RegisterRequest request);

    void verifyEmail(String token);

    AuthResponse login(LoginRequest request);

    AuthResponse refresh(TokenRefreshRequest request);

    void forgotPassword(PasswordForgotRequest request);

    void resetPassword(PasswordResetRequest request);

    void freezeAccount(String email);
}
