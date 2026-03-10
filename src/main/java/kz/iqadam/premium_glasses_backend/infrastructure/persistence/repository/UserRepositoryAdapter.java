package kz.iqadam.premium_glasses_backend.infrastructure.persistence.repository;

import kz.iqadam.premium_glasses_backend.domain.model.User;
import kz.iqadam.premium_glasses_backend.domain.repository.UserRepository;
import kz.iqadam.premium_glasses_backend.infrastructure.persistence.mapper.UserMapper;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {
    private final SpringUserJpaRepository repository;

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return repository.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public User save(User user) {
        return UserMapper.toDomain(repository.save(UserMapper.toEntity(user)));
    }
}
