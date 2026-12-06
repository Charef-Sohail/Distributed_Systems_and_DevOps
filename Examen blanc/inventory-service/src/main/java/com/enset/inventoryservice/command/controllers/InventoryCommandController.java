package com.enset.inventoryservice.command.controllers;

import com.enset.inventoryservice.commonapi.commands.CreateCategoryCommand;
import com.enset.inventoryservice.commonapi.commands.CreateProductCommand;
import com.enset.inventoryservice.commonapi.commands.UpdateProductStockCommand;
import com.enset.inventoryservice.commonapi.dtos.CategoryRequestDTO;
import com.enset.inventoryservice.commonapi.dtos.ProductRequestDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/inventory")
@RequiredArgsConstructor
public class InventoryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/categories")
    public CompletableFuture<String> createCategory(@RequestBody CategoryRequestDTO dto) {
        return commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                dto.nom(),
                dto.description()
        ));
    }

    @PostMapping("/products")
    public CompletableFuture<String> createProduct(@RequestBody ProductRequestDTO dto) {
        return commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                dto.nom(),
                dto.prix(),
                dto.quantiteStock(),
                dto.etat(),
                dto.categoryId()
        ));
    }

    @PutMapping("/products/{id}/stock")
    public CompletableFuture<String> updateStock(@PathVariable String id, @RequestParam int quantiteCommandee) {
        return commandGateway.send(new UpdateProductStockCommand(id, quantiteCommandee));
    }
}