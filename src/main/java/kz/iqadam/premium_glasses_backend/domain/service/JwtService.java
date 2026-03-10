package kz.iqadam.premium_glasses_backend.domain.service;

import java.util.UUID;

public interface JwtService {
    String generateAccessToken(UUID userId, String email);

    UUID parseUserId(String token);

    boolean isValid(String token);
}
