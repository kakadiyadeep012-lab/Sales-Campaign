package com.example.Sales.Campaign.management.system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SalesCampaignManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesCampaignManagementSystemApplication.class, args);
	}

}
