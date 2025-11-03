package com.example.Sales.Campaign.management.system.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

public class ProductPageResponse {
    private List<Product> products;
    private int page;
    private int pageSize;
    private int totalPages;

    public ProductPageResponse(List<Product> products, int page, int pageSize, int totalPages) {
        this.products = products;
        this.page = page;
        this.pageSize = pageSize;
        this.totalPages = totalPages;
    }
}
