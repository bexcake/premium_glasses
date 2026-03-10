package kz.iqadam.premium_glasses_backend.presentation.controller;

import kz.iqadam.premium_glasses_backend.application.usecase.AuthUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserManagementController {
    private final AuthUseCase authUseCase;

    @PatchMapping("/freeze")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> freeze(@RequestParam String email) {
        authUseCase.freezeAccount(email);
        return ResponseEntity.noContent().build();
    }
}
