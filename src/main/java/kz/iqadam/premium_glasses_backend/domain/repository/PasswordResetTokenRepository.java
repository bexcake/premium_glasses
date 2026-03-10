package kz.iqadam.premium_glasses_backend.domain.repository;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

public interface PasswordResetTokenRepository {
    String create(UUID userId, OffsetDateTime expiresAt);

    Optional<UUID> consumeValid(String token, OffsetDateTime now);
}
