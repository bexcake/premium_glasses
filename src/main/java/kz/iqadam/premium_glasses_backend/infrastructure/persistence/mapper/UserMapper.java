package kz.iqadam.premium_glasses_backend.infrastructure.persistence.mapper;

import kz.iqadam.premium_glasses_backend.domain.model.User;
import kz.iqadam.premium_glasses_backend.domain.model.UserRole;
import kz.iqadam.premium_glasses_backend.infrastructure.persistence.entity.UserEntity;

public final class UserMapper {
    private UserMapper() {
    }

    public static User toDomain(UserEntity entity) {
        return User.builder()
            .id(entity.getId())
            .email(entity.getEmail())
            .passwordHash(entity.getPasswordHash())
            .firstName(entity.getFirstName())
            .lastName(entity.getLastName())
            .emailVerified(entity.isEmailVerified())
            .accountStatus(entity.getAccountStatus())
            .role(entity.getRole() == null ? UserRole.USER : entity.getRole())
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .build();
    }

    public static UserEntity toEntity(User domain) {
        UserEntity entity = new UserEntity();
        entity.setId(domain.getId());
        entity.setEmail(domain.getEmail());
        entity.setPasswordHash(domain.getPasswordHash());
        entity.setFirstName(domain.getFirstName());
        entity.setLastName(domain.getLastName());
        entity.setEmailVerified(domain.isEmailVerified());
        entity.setAccountStatus(domain.getAccountStatus());
        entity.setRole(domain.getRole() == null ? UserRole.USER : domain.getRole());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}
