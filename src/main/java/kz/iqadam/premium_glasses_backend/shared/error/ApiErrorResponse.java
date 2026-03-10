package kz.iqadam.premium_glasses_backend.shared.error;

import java.time.OffsetDateTime;
import java.util.List;

public record ApiErrorResponse(
    OffsetDateTime timestamp,
    int status,
    String error,
    String code,
    String message,
    String path,
    List<ApiFieldError> fieldErrors
) {
}
