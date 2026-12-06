package com.enset.orderservice.query.controllers;

import com.enset.orderservice.commonapi.dtos.OrderListResponse;
import com.enset.orderservice.commonapi.queries.GetAllOrdersQuery;
import com.enset.orderservice.commonapi.queries.GetOrderByIdQuery;
import com.enset.orderservice.query.entities.Order;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/orders")
@RequiredArgsConstructor
public class OrderQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Order>> getAllOrders() {
        return queryGateway.query(
                new GetAllOrdersQuery(),
                ResponseTypes.instanceOf(OrderListResponse.class)
        ).thenApply(OrderListResponse::orders);
    }

    @GetMapping("/{id}")
    public CompletableFuture<Order> getOrderById(@PathVariable String id) {
        return queryGateway.query(
                new GetOrderByIdQuery(id),
                ResponseTypes.instanceOf(Order.class)
        );
    }
}