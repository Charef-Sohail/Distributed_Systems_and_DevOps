package net.bouderhem.anass.orderservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;
import net.bouderhem.anass.orderservice.entities.Order;

@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder @ToString
public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
}
