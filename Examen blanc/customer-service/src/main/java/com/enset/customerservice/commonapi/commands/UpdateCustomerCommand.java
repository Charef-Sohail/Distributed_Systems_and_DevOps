package com.enset.customerservice.commonapi.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}