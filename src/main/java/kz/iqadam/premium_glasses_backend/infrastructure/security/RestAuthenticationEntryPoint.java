package kz.iqadam.premium_glasses_backend.infrastructure.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import kz.iqadam.premium_glasses_backend.shared.error.ApiErrorWriter;
import kz.iqadam.premium_glasses_backend.shared.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final ApiErrorWriter apiErrorWriter;

    @Override
    public void commence(
        HttpServletRequest request,
        HttpServletResponse response,
        AuthenticationException authException
    ) throws IOException, ServletException {
        apiErrorWriter.write(
            response,
            HttpStatus.UNAUTHORIZED,
            ErrorCode.AUTHENTICATION_REQUIRED,
            "Authentication is required to access this resource",
            request.getRequestURI()
        );
    }
}
