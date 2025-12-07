package com.WebfluxCURDPST.service;

import com.WebfluxCURDPST.entity.Product;
import com.WebfluxCURDPST.mapper.ProductMapper;
import com.WebfluxCURDPST.repo.ProductRepository;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.Mockito.times;

// Test class for ProductService
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    @Test
    void testGetAllProducts() {
        // Arrange
        Product product = new Product("1", "Pen", BigDecimal.valueOf(10.5), "Stationery");
        ProductDTO productDTO = new ProductDTO("1", "Pen", BigDecimal.valueOf(10.5), "Stationery");

        Mockito.when(productRepository.findAll()).thenReturn(Flux.just(product));
        Mockito.when(productMapper.toDto(product)).thenReturn(productDTO);

        // Act
        Flux<ProductDTO> result = productService.getAllProducts(0, 1, "name", "asc");

        // Assert
        StepVerifier.create(result)
                .expectNext(productDTO)
                .verifyComplete();

        Mockito.verify(productRepository, times(1)).findAll();
        Mockito.verify(productMapper, times(1)).toDto(product);
    }
}

