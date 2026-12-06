package com.enset.customerservice.command.controllers;

import lombok.RequiredArgsConstructor;
import com.enset.customerservice.commonapi.commands.CreateCustomerCommand;
import com.enset.customerservice.commonapi.commands.UpdateCustomerCommand;
import com.enset.customerservice.commonapi.dtos.CustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
@RequiredArgsConstructor
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createCustomer(@RequestBody CustomerRequestDTO dto) {
        return commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                dto.nom(),
                dto.adresse(),
                dto.email(),
                dto.telephone()
        ));
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateCustomer(@PathVariable String id, @RequestBody CustomerRequestDTO dto) {
        return commandGateway.send(new UpdateCustomerCommand(
                id,
                dto.nom(),
                dto.adresse(),
                dto.email(),
                dto.telephone()
        ));
    }
}