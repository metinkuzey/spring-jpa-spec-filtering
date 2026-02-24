package com.metinkuzey.specfiltering.infrastructure.config;

import com.metinkuzey.specfiltering.domain.model.Product;
import com.metinkuzey.specfiltering.domain.model.ProductStatus;
import com.metinkuzey.specfiltering.infrastructure.persistence.ProductRepository;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }
        Instant now = Instant.now();
        productRepository.saveAll(List.of(
                new Product("ThinkPad T14", "laptop", new BigDecimal("1499.00"), ProductStatus.ACTIVE, now.minus(30, ChronoUnit.DAYS)),
                new Product("Magic Mouse", "accessory", new BigDecimal("99.00"), ProductStatus.ACTIVE, now.minus(4, ChronoUnit.DAYS)),
                new Product("4K Monitor", "display", new BigDecimal("599.90"), ProductStatus.ACTIVE, now.minus(12, ChronoUnit.DAYS)),
                new Product("Legacy Dock", "accessory", new BigDecimal("149.50"), ProductStatus.INACTIVE, now.minus(90, ChronoUnit.DAYS)),
                new Product("Mechanical Keyboard", "accessory", new BigDecimal("129.99"), ProductStatus.ACTIVE, now.minus(1, ChronoUnit.DAYS))
        ));
        log.info("Seeded demo products for query examples");
    }
}
