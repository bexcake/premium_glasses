package kz.iqadam.premium_glasses_backend.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;
import lombok.Builder;
import lombok.Value;

@Value
@Builder(toBuilder = true)
public class User {
    UUID id;
    String email;
    String passwordHash;
    String firstName;
    String lastName;
    boolean emailVerified;
    AccountStatus accountStatus;
    UserRole role;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}
