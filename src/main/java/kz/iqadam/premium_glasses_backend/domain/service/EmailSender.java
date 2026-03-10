package kz.iqadam.premium_glasses_backend.domain.service;

public interface EmailSender {
    void sendVerificationEmail(String email, String token);

    void sendPasswordResetEmail(String email, String token);
}
