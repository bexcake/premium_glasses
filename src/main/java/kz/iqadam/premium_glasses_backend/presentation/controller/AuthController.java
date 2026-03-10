package kz.iqadam.premium_glasses_backend.presentation.controller;

import jakarta.validation.Valid;
import kz.iqadam.premium_glasses_backend.application.dto.AuthResponse;
import kz.iqadam.premium_glasses_backend.application.dto.LoginRequest;
import kz.iqadam.premium_glasses_backend.application.dto.PasswordForgotRequest;
import kz.iqadam.premium_glasses_backend.application.dto.PasswordResetRequest;
import kz.iqadam.premium_glasses_backend.application.dto.RegisterRequest;
import kz.iqadam.premium_glasses_backend.application.dto.TokenRefreshRequest;
import kz.iqadam.premium_glasses_backend.application.usecase.AuthUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthUseCase authUseCase;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterRequest request) {
        authUseCase.register(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/verify-email")
    public ResponseEntity<Void> verifyEmail(@RequestParam String token) {
        authUseCase.verifyEmail(token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(authUseCase.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody @Valid TokenRefreshRequest request) {
        return ResponseEntity.ok(authUseCase.refresh(request));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Void> forgotPassword(@RequestBody @Valid PasswordForgotRequest request) {
        authUseCase.forgotPassword(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Void> resetPassword(@RequestBody @Valid PasswordResetRequest request) {
        authUseCase.resetPassword(request);
        return ResponseEntity.ok().build();
    }
}
