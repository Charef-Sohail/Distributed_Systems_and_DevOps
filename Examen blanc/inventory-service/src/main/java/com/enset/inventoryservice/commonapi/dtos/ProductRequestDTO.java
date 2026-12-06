package com.enset.inventoryservice.commonapi.dtos;

import com.enset.inventoryservice.commonapi.enums.ProductState;

public record ProductRequestDTO(
        String nom,
        double prix,
        int quantiteStock,
        ProductState etat,
        String categoryId
) {}