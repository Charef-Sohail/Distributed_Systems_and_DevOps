package com.enset.customerservice.commonapi.dtos;

public record CustomerRequestDTO(
        String nom,
        String adresse,
        String email,
        String telephone
) {}
