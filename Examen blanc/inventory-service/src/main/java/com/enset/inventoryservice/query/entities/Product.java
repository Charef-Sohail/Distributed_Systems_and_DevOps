package com.enset.inventoryservice.query.entities;

import com.enset.inventoryservice.commonapi.enums.ProductState;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id
    private String id;
    private String nom;
    private double prix;
    private int quantiteStock;

    @Enumerated(EnumType.STRING)
    private ProductState etat;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}