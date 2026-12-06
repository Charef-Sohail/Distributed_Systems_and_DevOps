package com.enset.customerservice.commonapi.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class CustomerUpdatedEvent {
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
