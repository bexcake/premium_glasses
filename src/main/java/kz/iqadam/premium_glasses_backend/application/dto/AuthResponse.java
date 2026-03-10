package kz.iqadam.premium_glasses_backend.application.dto;

public record AuthResponse(String accessToken, String refreshToken, String tokenType, String role) {
    public static AuthResponse of(String accessToken, String refreshToken, String role) {
        return new AuthResponse(accessToken, refreshToken, "Bearer", role);
    }
}
