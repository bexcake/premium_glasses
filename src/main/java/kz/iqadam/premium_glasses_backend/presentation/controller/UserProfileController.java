package kz.iqadam.premium_glasses_backend.presentation.controller;

import kz.iqadam.premium_glasses_backend.application.dto.CurrentUserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {
    @GetMapping("/me")
    public ResponseEntity<CurrentUserResponse> me(Authentication authentication) {
        return ResponseEntity.ok(new CurrentUserResponse(
            authentication.getName(),
            authentication.getAuthorities().stream().map(grantedAuthority -> grantedAuthority.getAuthority()).toList()
        ));
    }
}
