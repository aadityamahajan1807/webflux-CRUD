package com.WebfluxCURDPST.mapper;

import com.WebfluxCURDPST.entity.Product;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductDTO dto);
    ProductDTO toDto(Product product);

}
