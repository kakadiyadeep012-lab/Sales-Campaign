package com.example.Sales.Campaign.management.system.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private String title;
    private double mrp;
    private double currentPrice;
    private double discount;
    private int inventoryCount;

}
