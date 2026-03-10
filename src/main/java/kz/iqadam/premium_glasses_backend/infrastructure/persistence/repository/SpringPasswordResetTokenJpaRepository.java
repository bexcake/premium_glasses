package kz.iqadam.premium_glasses_backend.infrastructure.persistence.repository;

import kz.iqadam.premium_glasses_backend.infrastructure.persistence.entity.PasswordResetTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringPasswordResetTokenJpaRepository extends JpaRepository<PasswordResetTokenEntity, String> {
}
