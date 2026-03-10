package kz.iqadam.premium_glasses_backend.shared.api;

public record FilterCriterion(String field, FilterOperator operator, String value) {
}
