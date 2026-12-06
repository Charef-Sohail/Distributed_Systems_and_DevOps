package com.enset.inventoryservice.commonapi.events;

import com.enset.inventoryservice.commonapi.enums.ProductState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class ProductStockUpdatedEvent {
    private String id;
    private int nouvelleQuantite;
    private ProductState nouvelEtat;
}