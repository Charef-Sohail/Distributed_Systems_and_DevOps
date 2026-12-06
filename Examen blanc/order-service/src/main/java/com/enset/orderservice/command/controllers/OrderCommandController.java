package com.enset.orderservice.command.controllers;

import com.enset.orderservice.commonapi.commands.CreateOrderCommand;
import com.enset.orderservice.commonapi.commands.UpdateOrderStatusCommand;
import com.enset.orderservice.commonapi.dtos.OrderRequestDTO;
import com.enset.orderservice.commonapi.enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
@RequiredArgsConstructor
public class OrderCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createOrder(@RequestBody OrderRequestDTO dto) {
        return commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                dto.customerId(),
                LocalDateTime.now(),
                dto.dateLivraison(),
                dto.adresseLivraison(),
                dto.orderLines()
        ));
    }

    @PutMapping("/{id}/status")
    public CompletableFuture<String> updateOrderStatus(@PathVariable String id, @RequestParam OrderStatus status) {
        return commandGateway.send(new UpdateOrderStatusCommand(id, status));
    }
}