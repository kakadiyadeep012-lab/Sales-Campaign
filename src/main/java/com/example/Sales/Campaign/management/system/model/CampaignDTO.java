package com.example.Sales.Campaign.management.system.model;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CampaignDTO {

    private String title;
    private String startDate;
    private String endDate;

    private List<ProductDiscountDTO> discounts;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ProductDiscountDTO {

        private int productId;
        private double discount;
    }
}
