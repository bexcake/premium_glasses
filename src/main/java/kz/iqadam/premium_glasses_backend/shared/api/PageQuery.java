package kz.iqadam.premium_glasses_backend.shared.api;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public record PageQuery(
    @Min(0) int page,
    @Min(1) @Max(100) int size
) {
    public static PageQuery defaultQuery() {
        return new PageQuery(0, 20);
    }

    public Pageable toPageable(SortQuery sortQuery) {
        if (sortQuery == null || sortQuery.field() == null || sortQuery.field().isBlank()) {
            return PageRequest.of(page, size);
        }

        Sort.Direction direction = sortQuery.direction() == SortDirection.DESC
            ? Sort.Direction.DESC
            : Sort.Direction.ASC;
        return PageRequest.of(page, size, Sort.by(direction, sortQuery.field()));
    }
}
