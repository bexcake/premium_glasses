package kz.iqadam.premium_glasses_backend.infrastructure.persistence.repository;

import kz.iqadam.premium_glasses_backend.domain.repository.RefreshTokenRepository;
import kz.iqadam.premium_glasses_backend.infrastructure.persistence.entity.RefreshTokenEntity;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RefreshTokenRepositoryAdapter implements RefreshTokenRepository {
    private final SpringRefreshTokenJpaRepository repository;

    @Override
    public String create(UUID userId, OffsetDateTime expiresAt) {
        RefreshTokenEntity entity = new RefreshTokenEntity();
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
