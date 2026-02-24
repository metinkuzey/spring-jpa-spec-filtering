package com.metinkuzey.specfiltering.application.port.in;

import com.metinkuzey.specfiltering.application.model.ProductSearchCriteria;
import com.metinkuzey.specfiltering.domain.model.Product;
import org.springframework.data.domain.Page;

public interface ProductQueryUseCase {

    Page<Product> search(ProductSearchCriteria criteria, int page, int size, String sortBy, String sortDirection);
}
