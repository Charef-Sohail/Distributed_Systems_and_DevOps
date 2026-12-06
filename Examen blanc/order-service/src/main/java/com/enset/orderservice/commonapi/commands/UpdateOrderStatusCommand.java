package com.enset.orderservice.commonapi.commands;

import com.enset.orderservice.commonapi.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateOrderStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private OrderStatus statut;
}