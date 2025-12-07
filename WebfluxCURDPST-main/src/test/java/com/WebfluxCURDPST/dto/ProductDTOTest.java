package com.WebfluxCURDPST.dto;

import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductDTOTest {

    @Test
    void testProductDTOFields() {
        ProductDTO dto = new ProductDTO("1", "Pen", (10.5), "Stationery");
        assertEquals("Pen", dto.getName());
    }
}
