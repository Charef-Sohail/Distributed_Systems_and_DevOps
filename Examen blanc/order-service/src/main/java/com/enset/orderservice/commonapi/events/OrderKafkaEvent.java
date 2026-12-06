package com.enset.orderservice.commonapi.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class OrderKafkaEvent {
    private String orderId;
    private String customerId;
    private double totalAmount;
    private long timestamp;
}