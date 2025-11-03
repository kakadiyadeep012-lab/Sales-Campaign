package com.example.Sales.Campaign.management.system.repository;

import com.example.Sales.Campaign.management.system.model.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceHistoryRepo extends JpaRepository<PriceHistory,Integer> {
}
