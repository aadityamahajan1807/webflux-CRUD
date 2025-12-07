package com.WebfluxCURDPST.mapper;

import com.WebfluxCURDPST.entity.Product;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;


class ProductMapperTest {

    private final ProductMapper mapper = Mappers.getMapper(ProductMapper.class);

    @Test
    void testToEntityAndDto() {
        ProductDTO dto = new ProductDTO("1", "Pen", BigDecimal.valueOf(10.5), "Stationery");
        Product entity = mapper.toEntity(dto);
        ProductDTO result = mapper.toDto(entity);

        assertEquals(dto.getName(), result.getName());
    }
}
