package com.metinkuzey.specfiltering.application.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.metinkuzey.specfiltering.application.exception.InvalidQueryException;
import com.metinkuzey.specfiltering.application.model.ProductSearchCriteria;
import com.metinkuzey.specfiltering.domain.model.Product;
import com.metinkuzey.specfiltering.infrastructure.persistence.ProductRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

class ProductQueryServiceTest {

    @Mock
    private ProductRepository productRepository;

    private ProductQueryService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new ProductQueryService(productRepository);
    }

    @Test
    void shouldRejectInvalidPriceRange() {
        ProductSearchCriteria criteria = new ProductSearchCriteria(
                null, null, new BigDecimal("20"), new BigDecimal("10"), null, null, null);

        assertThrows(InvalidQueryException.class,
                () -> service.search(criteria, 0, 20, "createdAt", "desc"));
    }

    @Test
    void shouldDelegateSearchToRepository() {
        ProductSearchCriteria criteria = new ProductSearchCriteria(
                "accessory", null, null, null, null, null, null);
        when(productRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());

        Page<?> result = service.search(criteria, 0, 20, "name", "asc");

        verify(productRepository).findAll(any(Specification.class), any(Pageable.class));
        Assertions.assertNotNull(result);
    }

    @Test
    void shouldRejectUnsupportedSortField() {
        ProductSearchCriteria criteria = new ProductSearchCriteria(null, null, null, null, null, null, null);
        assertThrows(InvalidQueryException.class,
                () -> service.search(criteria, 0, 20, "notAllowed", "asc"));
    }
}
