package com.metinkuzey.specfiltering.application.model;

import com.metinkuzey.specfiltering.domain.model.ProductStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record ProductSearchCriteria(
        String category,
        ProductStatus status,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String query,
        Instant createdAfter,
        Instant createdBefore
) {
}
