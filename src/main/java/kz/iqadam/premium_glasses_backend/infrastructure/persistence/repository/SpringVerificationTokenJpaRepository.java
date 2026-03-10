package kz.iqadam.premium_glasses_backend.infrastructure.persistence.repository;

import kz.iqadam.premium_glasses_backend.infrastructure.persistence.entity.VerificationTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringVerificationTokenJpaRepository extends JpaRepository<VerificationTokenEntity, String> {
}
