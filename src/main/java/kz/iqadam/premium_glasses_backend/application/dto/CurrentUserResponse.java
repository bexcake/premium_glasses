package kz.iqadam.premium_glasses_backend.application.dto;

import java.util.List;

public record CurrentUserResponse(String email, List<String> roles) {
}
