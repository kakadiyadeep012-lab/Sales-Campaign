package com.example.Sales.Campaign.management.system.repository;

import com.example.Sales.Campaign.management.system.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignRepo extends JpaRepository<Campaign,Integer> {


}
