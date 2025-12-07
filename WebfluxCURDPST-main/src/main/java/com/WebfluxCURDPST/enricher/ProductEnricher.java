package com.WebfluxCURDPST.enricher;

import com.WebfluxCURDPST.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductEnricher {

    public Product enrich(Product product){
        product.setDescription(product.getDescription()!= null ? product.getDescription() : "No Description");
        return product;
    }
}
