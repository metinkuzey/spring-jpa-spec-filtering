package com.metinkuzey.specfiltering.web.mapper;

import com.metinkuzey.specfiltering.domain.model.Product;
import com.metinkuzey.specfiltering.web.dto.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getStatus(),
                product.getCreatedAt());
    }
}
