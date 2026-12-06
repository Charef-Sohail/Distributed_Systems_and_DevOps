package com.enset.orderservice.commonapi.events;

import com.enset.orderservice.commonapi.dtos.OrderLineDTO;
import com.enset.orderservice.commonapi.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Getter @AllArgsConstructor @NoArgsConstructor
public class OrderCreatedEvent {
    private String id;
    private String customerId;
    private LocalDateTime dateCommande;
    private LocalDateTime dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private List<OrderLineDTO> orderLines;
}