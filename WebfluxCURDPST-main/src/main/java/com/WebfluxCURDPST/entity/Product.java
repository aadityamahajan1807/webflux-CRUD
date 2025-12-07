package com.WebfluxCURDPST.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "Product")
public class Product {

    @Id
    private String id;
    private String name;
    private String description;
    private Double price;
    private String category;

    public Product(String number, String pen, BigDecimal bigDecimal, String stationery) {
    }
}

