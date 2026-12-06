package com.enset.inventoryservice.commonapi.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class CategoryCreatedEvent {
    private String id;
    private String nom;
    private String description;
}