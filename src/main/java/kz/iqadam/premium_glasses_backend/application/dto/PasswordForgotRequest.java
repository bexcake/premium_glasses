package kz.iqadam.premium_glasses_backend.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PasswordForgotRequest(@Email @NotBlank String email) {
}
