package kz.iqadam.premium_glasses_backend.domain.repository;

import kz.iqadam.premium_glasses_backend.domain.model.User;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User> findByEmail(String email);

    Optional<User> findById(UUID id);

    User save(User user);
}
