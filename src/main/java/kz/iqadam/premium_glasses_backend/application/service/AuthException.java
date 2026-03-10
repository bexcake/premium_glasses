package kz.iqadam.premium_glasses_backend.application.service;

import kz.iqadam.premium_glasses_backend.shared.error.ApiException;
import kz.iqadam.premium_glasses_backend.shared.error.ErrorCode;
import org.springframework.http.HttpStatus;

public class AuthException extends ApiException {
    private AuthException(HttpStatus status, ErrorCode errorCode, String message) {
        super(status, errorCode, message);
    }

    public static AuthException emailAlreadyInUse() {
        return new AuthException(HttpStatus.CONFLICT, ErrorCode.USER_EMAIL_ALREADY_IN_USE, "Email already in use");
    }

    public static AuthException invalidCredentials() {
        return new AuthException(HttpStatus.UNAUTHORIZED, ErrorCode.AUTH_INVALID_CREDENTIALS, "Invalid credentials");
    }

    public static AuthException emailNotVerified() {
        return new AuthException(HttpStatus.FORBIDDEN, ErrorCode.AUTH_EMAIL_NOT_VERIFIED, "Email is not verified");
    }

    public static AuthException accountFrozen() {
        return new AuthException(HttpStatus.FORBIDDEN, ErrorCode.AUTH_ACCOUNT_FROZEN, "Account is frozen");
    }

    public static AuthException invalidVerificationToken() {
        return new AuthException(
            HttpStatus.BAD_REQUEST,
            ErrorCode.AUTH_INVALID_VERIFICATION_TOKEN,
            "Invalid verification token"
        );
    }

    public static AuthException invalidRefreshToken() {
        return new AuthException(HttpStatus.UNAUTHORIZED, ErrorCode.AUTH_INVALID_REFRESH_TOKEN, "Invalid refresh token");
    }

    public static AuthException invalidResetToken() {
        return new AuthException(HttpStatus.BAD_REQUEST, ErrorCode.AUTH_INVALID_RESET_TOKEN, "Invalid reset token");
    }

    public static AuthException userNotFound() {
        return new AuthException(HttpStatus.NOT_FOUND, ErrorCode.USER_NOT_FOUND, "User not found");
    }
}
