package com.metinkuzey.specfiltering.application.spec;

import com.metinkuzey.specfiltering.application.model.ProductSearchCriteria;
import com.metinkuzey.specfiltering.domain.model.Product;
import org.springframework.data.jpa.domain.Specification;

public final class ProductSpecifications {

    private ProductSpecifications() {
    }

    public static Specification<Product> fromCriteria(ProductSearchCriteria criteria) {
        return Specification
                .where(categoryEquals(criteria.category()))
                .and(statusEquals(criteria.status() == null ? null : criteria.status().name()))
                .and(priceGte(criteria.minPrice() == null ? null : criteria.minPrice().doubleValue()))
                .and(priceLte(criteria.maxPrice() == null ? null : criteria.maxPrice().doubleValue()))
                .and(queryContains(criteria.query()))
                .and(createdAtGte(criteria.createdAfter() == null ? null : criteria.createdAfter().toString()))
                .and(createdAtLte(criteria.createdBefore() == null ? null : criteria.createdBefore().toString()));
    }

    private static Specification<Product> categoryEquals(String category) {
        return (root, query, cb) -> {
            if (category == null || category.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(cb.lower(root.get("category")), category.toLowerCase());
        };
    }

    private static Specification<Product> statusEquals(String status) {
        return (root, query, cb) -> {
            if (status == null || status.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("status").as(String.class), status);
        };
    }

    private static Specification<Product> priceGte(Double minPrice) {
        return (root, query, cb) -> minPrice == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    private static Specification<Product> priceLte(Double maxPrice) {
        return (root, query, cb) -> maxPrice == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.get("price"), maxPrice);
    }

    private static Specification<Product> queryContains(String queryText) {
        return (root, query, cb) -> {
            if (queryText == null || queryText.isBlank()) {
                return cb.conjunction();
            }
            String likePattern = "%" + queryText.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), likePattern),
                    cb.like(cb.lower(root.get("category")), likePattern)
            );
        };
    }

    private static Specification<Product> createdAtGte(String createdAfterIso) {
        return (root, query, cb) -> createdAfterIso == null
                ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("createdAt").as(String.class), createdAfterIso);
    }

    private static Specification<Product> createdAtLte(String createdBeforeIso) {
        return (root, query, cb) -> createdBeforeIso == null
                ? cb.conjunction()
                : cb.lessThanOrEqualTo(root.get("createdAt").as(String.class), createdBeforeIso);
    }
}
