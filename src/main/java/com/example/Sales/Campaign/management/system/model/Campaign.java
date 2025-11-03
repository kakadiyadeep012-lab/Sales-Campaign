package com.example.Sales.Campaign.management.system.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cId;

    private String title;
    private LocalDate startDate;
    private LocalDate endDate;

   @OneToMany(mappedBy = "campaign",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
   @JsonManagedReference
   private List<CampaignDiscount> discounts;

}
