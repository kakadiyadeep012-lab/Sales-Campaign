package com.example.Sales.Campaign.management.system.controller;

import com.example.Sales.Campaign.management.system.model.CampaignDTO;
import com.example.Sales.Campaign.management.system.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final ProductService productService;

    public CampaignController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/start")
    public ResponseEntity<String> createCampaign(@RequestBody CampaignDTO campaignDTO) {
        try {
            productService.createCampaign(campaignDTO);
            return ResponseEntity.ok("Campaign created");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to create campaign: " + e.getMessage());
        }
    }
}
