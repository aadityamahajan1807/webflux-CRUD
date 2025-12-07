package com.WebfluxCURDPST.service;

import com.WebfluxCURDPST.enricher.ProductEnricher;
import com.WebfluxCURDPST.entity.Product;
import com.WebfluxCURDPST.exception.ProductNotFoundException;
import com.WebfluxCURDPST.mapper.ProductMapper;
import com.WebfluxCURDPST.repo.ProductRepository;
import com.WebfluxCURDPST.validator.ProductValidator;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.reactivestreams.Publisher;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;
    private final ProductValidator validator;
    private final ProductEnricher enricher;

    public ProductService(ProductRepository repository, ProductMapper mapper,
                          ProductValidator validator, ProductEnricher enricher) {
        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
        this.enricher = enricher;
    }

    public Mono<ProductDTO> create(ProductDTO dto){
        return Mono.fromCallable(()-> {
            validator.validate(dto);
            return Optional.ofNullable(mapper.toEntity(dto))
                    .orElseThrow(() -> new RuntimeException("Mapping from dto to entity failed"));
        })
                .map(enricher::enrich)
                .flatMap(repository::save)
                .map(mapper::toDto)
                .onErrorResume(e->Mono.error(new RuntimeException("Failed to create product" , e)));
    }

    public  Flux<ProductDTO> getAllProducts(int page, int size, String sortField, String direction) {
        return repository.findAll()
                .sort((p1, p2) -> direction.equalsIgnoreCase("desc")
                        ? compareFields(p2, p1, sortField)
                        : compareFields(p1, p2, sortField))
                .skip((long) page * size)
                .take(size)
                .map(mapper::toDto)
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to fetch products", e)));
    }

    private int compareFields(Product p1, Product p2, String field) {
        try {
            switch (field) {
                case "name": return p1.getName().compareToIgnoreCase(p2.getName());
                case "price": return p1.getPrice().compareTo(p2.getPrice());
                case "category": return p1.getCategory().compareToIgnoreCase(p2.getCategory());
                default: return 0;
            }
        } catch (Exception e) {
            return 0; // fallback in case of nulls
        }
    }

    public Mono<ProductDTO> getProductById(String id){
        return repository.findById(id)
                .map(mapper::toDto)
                .switchIfEmpty(Mono.error(new ProductNotFoundException("Product not found")))
                .onErrorResume(e->Mono.error(new RuntimeException("Failed to retrieve product" , e)));
    }

    public Mono<ProductDTO> updateProduct(String id, ProductDTO dto) {
        validator.validate(dto);
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ProductNotFoundException("Product not found")))
                .flatMap(existing -> {
                    Product updated = mapper.toEntity(dto);
                    updated.setId(id);  // preserve ID
                    return repository.save(enricher.enrich(updated));
                })
                .map(mapper::toDto);
    }

    public Mono<Void> deleteProduct(String id) {
        return repository.deleteById(id)
                .onErrorResume(e -> Mono.error(new RuntimeException("Failed to delete product", e)));
    }

}

