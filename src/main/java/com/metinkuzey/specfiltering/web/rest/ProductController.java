package com.metinkuzey.specfiltering.web.rest;

import com.metinkuzey.specfiltering.application.model.ProductSearchCriteria;
import com.metinkuzey.specfiltering.application.port.in.ProductQueryUseCase;
import com.metinkuzey.specfiltering.domain.model.ProductStatus;
import com.metinkuzey.specfiltering.web.dto.PagedResponse;
import com.metinkuzey.specfiltering.web.dto.ProductResponse;
import com.metinkuzey.specfiltering.web.mapper.ProductMapper;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.math.BigDecimal;
import java.time.Instant;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductQueryUseCase productQueryUseCase;
    private final ProductMapper productMapper;

    public ProductController(ProductQueryUseCase productQueryUseCase, ProductMapper productMapper) {
        this.productQueryUseCase = productQueryUseCase;
        this.productMapper = productMapper;
    }

    @GetMapping
    public PagedResponse<ProductResponse> search(
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "status", required = false) ProductStatus status,
            @RequestParam(name = "minPrice", required = false) BigDecimal minPrice,
            @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
            @RequestParam(name = "query", required = false) String query,
            @RequestParam(name = "createdAfter", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdAfter,
            @RequestParam(name = "createdBefore", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdBefore,
            @RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
            @RequestParam(name = "size", defaultValue = "20") @Min(1) @Max(100) int size,
            @RequestParam(name = "sortBy", defaultValue = "createdAt") String sortBy,
            @RequestParam(name = "sortDir", defaultValue = "desc") String sortDir
    ) {
        ProductSearchCriteria criteria = new ProductSearchCriteria(
                category,
                status,
                minPrice,
                maxPrice,
                query,
                createdAfter,
                createdBefore);

        var result = productQueryUseCase.search(criteria, page, size, sortBy, sortDir);
        return new PagedResponse<>(
                result.getContent().stream().map(productMapper::toResponse).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages());
    }
}
