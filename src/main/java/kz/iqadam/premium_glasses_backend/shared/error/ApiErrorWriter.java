package kz.iqadam.premium_glasses_backend.shared.error;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

@Component
public class ApiErrorWriter {
    private final ObjectMapper objectMapper;

    public ApiErrorWriter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public void write(
        HttpServletResponse response,
        HttpStatus status,
        ErrorCode errorCode,
        String message,
        String path
    ) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(
            response.getOutputStream(),
            new ApiErrorResponse(
                OffsetDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                errorCode.name(),
                message,
                path,
                null
            )
        );
    }

    public ApiErrorResponse build(
        HttpStatus status,
        ErrorCode errorCode,
        String message,
        String path,
        List<ApiFieldError> fieldErrors
    ) {
        return new ApiErrorResponse(
            OffsetDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            errorCode.name(),
            message,
            path,
            fieldErrors == null || fieldErrors.isEmpty() ? null : fieldErrors
        );
    }
}
