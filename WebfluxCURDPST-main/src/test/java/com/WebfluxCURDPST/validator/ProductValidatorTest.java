package com.WebfluxCURDPST.validator;

import com.WebfluxCURDPST.entity.Product;
import com.WebfluxCURDPST.exception.ProductValidationException;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductValidatorTest {

    private final ProductValidator validator = new ProductValidator();

    @Test
    void testValidProduct() {
        ProductDTO product = new ProductDTO("1", "Pen", BigDecimal.valueOf(10.5), "Stationery");
        assertDoesNotThrow(() -> validator.validate(product));
    }

    @Test
    void testInvalidProduct() {
        ProductDTO invalidProduct = new ProductDTO("1", (String) null, (BigDecimal) null, null);
        assertThrows(ProductValidationException.class, () -> validator.validate(invalidProduct));
    }

}
