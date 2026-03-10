package kz.iqadam.premium_glasses_backend.shared.api;

public record SortQuery(String field, SortDirection direction) {
    public static SortQuery of(String field, SortDirection direction) {
        return new SortQuery(field, direction == null ? SortDirection.ASC : direction);
    }
}
