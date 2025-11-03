package com.example.Sales.Campaign.management.system.controller;

import com.example.Sales.Campaign.management.system.model.*;
import com.example.Sales.Campaign.management.system.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/list")
    public ProductPageResponse getProducts(@RequestParam int page, @RequestParam int size){
        return productService.getProduct(page, size);
    }

    @GetMapping("/campaigns-info")
    public Map<String, List<Campaign>> getAllCampaigns() {
        return productService.getAllCampaigns();
    }
}
