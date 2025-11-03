package com.example.Sales.Campaign.management.system.service;

import com.example.Sales.Campaign.management.system.model.*;
import com.example.Sales.Campaign.management.system.repository.CampaignRepo;
import com.example.Sales.Campaign.management.system.repository.PriceHistoryRepo;
import com.example.Sales.Campaign.management.system.repository.ProductRepo;
import jakarta.persistence.ManyToOne;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    @Autowired
    CampaignRepo campaignRepo;

    @Autowired
    PriceHistoryRepo history;

    public Product saveProduct(ProductDTO dto){

        Product product=Product.builder()
                .title(dto.getTitle())
                .mrp(dto.getMrp())
                .currentPrice(dto.getCurrentPrice())
                .discount(dto.getDiscount())
                .inventoryCount(dto.getInventoryCount())
                .build();
        return productRepo.save(product);
    }

    public List<Product> saveProducts(List<ProductDTO> list) {
        return list.stream().map(this::saveProduct).collect(Collectors.toList());
    }

    
    public ProductPageResponse getProduct(int page,int pageSize){
        Pageable pageable=PageRequest.of(page,pageSize);
        Page<Product> productPage=productRepo.findAll(pageable);

        return new ProductPageResponse(
                productPage.getContent(),
                page,
                pageSize,
                productPage.getTotalPages()
        );
    }

        public void createCampaign(CampaignDTO campaignDTO){
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            Campaign campaign = new Campaign();

            campaign.setTitle(campaignDTO.getTitle());
            campaign.setStartDate(LocalDate.parse(campaignDTO.getStartDate(), formatter));
            campaign.setEndDate(LocalDate.parse(campaignDTO.getEndDate(), formatter));
            List<CampaignDiscount> discounts = new ArrayList<>();

            for (CampaignDTO.ProductDiscountDTO pd : campaignDTO.getDiscounts()) {
                Product product = productRepo.findById(pd.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not Found" + pd.getProductId()));

                double oldPrice = product.getCurrentPrice();
                double discountedPrice = product.getMrp() - (product.getMrp() * pd.getDiscount() / 100);

                PriceHistory priceHistory = new PriceHistory();
                priceHistory.setProduct(product);
                priceHistory.setOldPrice(oldPrice);
                priceHistory.setNewPrice(discountedPrice);
                priceHistory.setChangeDate(LocalDate.now());
                history.save(priceHistory);

                CampaignDiscount campaignDiscount = new CampaignDiscount();
                campaignDiscount.setCampaign(campaign);
                campaignDiscount.setProduct(product);
                campaignDiscount.setDiscount(pd.getDiscount());
                discounts.add(campaignDiscount);
                product.setCurrentPrice(discountedPrice);
                productRepo.save(product);
            }

            campaign.setDiscounts(discounts);

            campaignRepo.save(campaign);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create campaign"+e.getMessage(),e);
        }
        }


    public Map<String, List<Campaign>> getAllCampaigns(){
        try {
            LocalDate today = LocalDate.now();
            List<Campaign> allCampaign = campaignRepo.findAll();

            List<Campaign> past = new ArrayList<>();
            List<Campaign> current = new ArrayList<>();
            List<Campaign> upcoming = new ArrayList<>();

            for (Campaign campaign : allCampaign) {

                LocalDate start = campaign.getStartDate();
                LocalDate end = campaign.getEndDate();
                if (end.isBefore(today)) {
                    past.add(campaign);
                } else if (start.isAfter(today)) {
                    upcoming.add(campaign);
                } else {
                    current.add(campaign);
                }
            }

            Map<String, List<Campaign>> response = new HashMap<>();
            response.put("pastCampaigns", past);
            response.put("currentCampaigns", current);
            response.put("upcomingCampaigns", upcoming);
            return response;
        }catch(Exception e){
            e.printStackTrace();
            throw new RuntimeException("Unable to fetch campaigns",e);
        }
    }



}
