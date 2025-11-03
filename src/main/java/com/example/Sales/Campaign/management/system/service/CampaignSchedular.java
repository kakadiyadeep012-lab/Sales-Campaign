package com.example.Sales.Campaign.management.system.service;

import com.example.Sales.Campaign.management.system.model.Campaign;
import com.example.Sales.Campaign.management.system.model.CampaignDiscount;
import com.example.Sales.Campaign.management.system.model.Product;
import com.example.Sales.Campaign.management.system.model.ProductDTO;
import com.example.Sales.Campaign.management.system.repository.CampaignRepo;
import com.example.Sales.Campaign.management.system.repository.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class CampaignSchedular {

    @Autowired
    ProductRepo productRepo;

    @Autowired
    CampaignRepo campaignRepo;

    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void restoreProductPrices(){

        LocalDate today=LocalDate.now();

        List<Campaign> expiredCampaigns = campaignRepo.findAll();

        for(Campaign campaign:expiredCampaigns){
            if(campaign.getEndDate().isBefore(today)){
                for(CampaignDiscount discount:campaign.getDiscounts()){
                    Product product=discount.getProduct();
                    product.setCurrentPrice(product.getMrp());
                    productRepo.save(product);
                }
            }
        }

    }
}
