package com.WebfluxCURDPST.validator;

import com.WebfluxCURDPST.exception.ProductValidationException;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductValidator {

    public void validate(ProductDTO dto){
        if(dto.getName() == null || dto.getName().isEmpty()){
            throw new ProductValidationException("Product name is required");
        }

        if(dto.getPrice() == null || dto.getPrice() <=0){
            throw new ProductValidationException("Product price must be positive");
        }
    }
}
