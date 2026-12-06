package com.enset.inventoryservice.query.controllers;

import com.enset.inventoryservice.commonapi.dtos.CategoryListResponse;
import com.enset.inventoryservice.commonapi.dtos.ProductListResponse;
import com.enset.inventoryservice.commonapi.queries.GetAllCategoriesQuery;
import com.enset.inventoryservice.commonapi.queries.GetAllProductsQuery;
import com.enset.inventoryservice.commonapi.queries.GetProductByIdQuery;
import com.enset.inventoryservice.query.entities.Category;
import com.enset.inventoryservice.query.entities.Product;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/inventory")
@RequiredArgsConstructor
public class InventoryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/categories")
    public CompletableFuture<List<Category>> getAllCategories() {
        return queryGateway.query(
                new GetAllCategoriesQuery(),
                ResponseTypes.instanceOf(CategoryListResponse.class)
        ).thenApply(CategoryListResponse::categories);
    }

    @GetMapping("/products")
    public CompletableFuture<List<Product>> getAllProducts() {
        return queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.instanceOf(ProductListResponse.class)
        ).thenApply(ProductListResponse::products);
    }

    @GetMapping("/products/{id}")
    public CompletableFuture<Product> getProductById(@PathVariable String id) {
        return queryGateway.query(
                new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(Product.class)
        );
    }
}