package com.WebfluxCURDPST.enricher;

import com.WebfluxCURDPST.entity.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ProductEnricherTest {

    private ProductEnricher enricher = new ProductEnricher();

    @Test
    void testEnrichProduct() {
        Product product = new Product("1", "Pen", BigDecimal.valueOf(10.5), "Stationery");
        Product enriched = enricher.enrich(product);
        assertNotNull(enriched);
        // Add more assertions if enriching modifies anything
    }
}
