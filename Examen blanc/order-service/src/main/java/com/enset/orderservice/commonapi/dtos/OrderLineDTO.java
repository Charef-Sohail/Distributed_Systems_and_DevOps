package com.enset.orderservice.commonapi.dtos;

public record OrderLineDTO(
        String productId,
        int quantite,
        double prixUnitaire,
        double remise
) {}