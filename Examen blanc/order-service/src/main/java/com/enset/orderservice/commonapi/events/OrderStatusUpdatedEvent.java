package com.enset.orderservice.commonapi.events;

import com.enset.orderservice.commonapi.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class OrderStatusUpdatedEvent {
    private String id;
    private OrderStatus statut;
}