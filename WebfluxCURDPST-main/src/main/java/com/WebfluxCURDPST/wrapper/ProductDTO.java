package com.WebfluxCURDPST.wrapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {

    private String name;
    private String description;
    private Double price;
    private String category;


    public ProductDTO(String number, String pen, BigDecimal bigDecimal, String stationery) {
    }
}
