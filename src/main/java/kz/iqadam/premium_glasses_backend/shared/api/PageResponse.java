package kz.iqadam.premium_glasses_backend.shared.api;

import java.util.List;
import org.springframework.data.domain.Page;

public record PageResponse<T>(
    List<T> items,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last,
    boolean empty,
    SortQuery sort,
    List<String> filterConventions
) {
    public static <T> PageResponse<T> from(Page<T> page, SortQuery sortQuery) {
        return new PageResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages(),
            page.isFirst(),
            page.isLast(),
            page.isEmpty(),
            sortQuery,
            List.of("filter[field][operator]=value", "operators: EQ, LIKE, GT, GTE, LT, LTE, IN")
        );
    }
}
