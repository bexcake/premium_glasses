package kz.iqadam.premium_glasses_backend.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PasswordResetRequest(
    @NotBlank String resetToken,
    @NotBlank @Size(min = 8, max = 128) String newPassword
) {
}
