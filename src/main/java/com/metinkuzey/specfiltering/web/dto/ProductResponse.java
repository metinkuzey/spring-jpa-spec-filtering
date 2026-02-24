package com.metinkuzey.specfiltering.web.dto;

import com.metinkuzey.specfiltering.domain.model.ProductStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(
        Long id,
        String name,
        String category,
        BigDecimal price,
        ProductStatus status,
        Instant createdAt
) {
}
