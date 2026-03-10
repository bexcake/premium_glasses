package kz.iqadam.premium_glasses_backend.infrastructure.email;

import kz.iqadam.premium_glasses_backend.domain.service.EmailSender;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SmtpEmailSender implements EmailSender {
    private final JavaMailSender mailSender;

    @Value("${app.mail.from:${spring.mail.username}}")
    private String from;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    @Override
    public void sendVerificationEmail(String email, String token) {
        String verifyLink = baseUrl + "/api/auth/verify-email?token=" + token;
        send(email, "Verify your email", "Welcome to Premium Glasses. Verify your email: " + verifyLink);
    }

    @Override
    public void sendPasswordResetEmail(String email, String token) {
        send(
            email,
            "Reset your password",
            "Your reset token: " + token + "\nThis token is valid for 2 hours."
        );
    }

    private void send(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
}
