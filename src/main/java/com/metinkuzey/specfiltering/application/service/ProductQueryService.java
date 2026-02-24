package com.metinkuzey.specfiltering.application.service;

import com.metinkuzey.specfiltering.application.exception.InvalidQueryException;
import com.metinkuzey.specfiltering.application.model.ProductSearchCriteria;
import com.metinkuzey.specfiltering.application.port.in.ProductQueryUseCase;
import com.metinkuzey.specfiltering.application.spec.ProductSpecifications;
import com.metinkuzey.specfiltering.domain.model.Product;
import com.metinkuzey.specfiltering.infrastructure.persistence.ProductRepository;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ProductQueryService implements ProductQueryUseCase {

    private static final Set<String> ALLOWED_SORTS = Set.of("name", "category", "price", "createdAt", "status");
    private final ProductRepository productRepository;

    public ProductQueryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Page<Product> search(ProductSearchCriteria criteria, int page, int size, String sortBy, String sortDirection) {
        validatePage(page, size);
        validatePrices(criteria);
        String safeSortBy = validateSortBy(sortBy);
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDirection) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, safeSortBy));
        return productRepository.findAll(ProductSpecifications.fromCriteria(criteria), pageable);
    }

    private void validatePage(int page, int size) {
        if (page < 0) {
            throw new InvalidQueryException("page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new InvalidQueryException("size must be in range 1..100");
        }
    }

    private void validatePrices(ProductSearchCriteria criteria) {
        if (criteria.minPrice() != null && criteria.maxPrice() != null
                && criteria.minPrice().compareTo(criteria.maxPrice()) > 0) {
            throw new InvalidQueryException("minPrice cannot be greater than maxPrice");
        }
    }

    private String validateSortBy(String sortBy) {
        String candidate = (sortBy == null || sortBy.isBlank()) ? "createdAt" : sortBy;
        if (!ALLOWED_SORTS.contains(candidate)) {
            throw new InvalidQueryException("unsupported sortBy: " + candidate);
        }
        return candidate;
    }
}
