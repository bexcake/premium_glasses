package kz.iqadam.premium_glasses_backend.infrastructure.persistence.repository;

import kz.iqadam.premium_glasses_backend.domain.repository.PasswordResetTokenRepository;
import kz.iqadam.premium_glasses_backend.infrastructure.persistence.entity.PasswordResetTokenEntity;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PasswordResetTokenRepositoryAdapter implements PasswordResetTokenRepository {
    private final SpringPasswordResetTokenJpaRepository repository;

    @Override
    public String create(UUID userId, OffsetDateTime expiresAt) {
        PasswordResetTokenEntity entity = new PasswordResetTokenEntity();
        entity.setToken(UUID.randomUUID().toString());
        entity.setUserId(userId);
        entity.setExpiresAt(expiresAt);
        entity.setConsumed(false);
        repository.save(entity);
        return entity.getToken();
    }

    @Override
    public Optional<UUID> consumeValid(String token, OffsetDateTime now) {
        return repository.findById(token)
            .filter(entity -> !entity.isConsumed() && entity.getExpiresAt().isAfter(now))
            .map(entity -> {
                entity.setConsumed(true);
                repository.save(entity);
                return entity.getUserId();
            });
    }
}
