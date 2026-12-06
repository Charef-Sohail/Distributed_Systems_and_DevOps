package com.enset.inventoryservice.query.handlers;

import com.enset.inventoryservice.commonapi.dtos.CategoryListResponse;
import com.enset.inventoryservice.commonapi.dtos.ProductListResponse;
import com.enset.inventoryservice.commonapi.events.CategoryCreatedEvent;
import com.enset.inventoryservice.commonapi.events.ProductCreatedEvent;
import com.enset.inventoryservice.commonapi.events.ProductStockUpdatedEvent;
import com.enset.inventoryservice.commonapi.queries.GetAllCategoriesQuery;
import com.enset.inventoryservice.commonapi.queries.GetAllProductsQuery;
import com.enset.inventoryservice.commonapi.queries.GetProductByIdQuery;
import com.enset.inventoryservice.query.entities.Category;
import com.enset.inventoryservice.query.entities.Product;
import com.enset.inventoryservice.query.repositories.CategoryRepository;
import com.enset.inventoryservice.query.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryEventHandler {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        Category category = Category.builder()
                .id(event.getId())
                .nom(event.getNom())
                .description(event.getDescription())
                .build();
        categoryRepository.save(category);
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Category category = event.getCategoryId() != null
                ? categoryRepository.findById(event.getCategoryId()).orElse(null)
                : null;

        Product product = Product.builder()
                .id(event.getId())
                .nom(event.getNom())
                .prix(event.getPrix())
                .quantiteStock(event.getQuantiteStock())
                .etat(event.getEtat())
                .category(category)
                .build();
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductStockUpdatedEvent event) {
        Product product = productRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
        product.setQuantiteStock(event.getNouvelleQuantite());
        product.setEtat(event.getNouvelEtat());
        productRepository.save(product);
    }

    @QueryHandler
    public CategoryListResponse handle(GetAllCategoriesQuery query) {
        return new CategoryListResponse(categoryRepository.findAll());
    }

    @QueryHandler
    public ProductListResponse handle(GetAllProductsQuery query) {
        return new ProductListResponse(productRepository.findAll());
    }

    @QueryHandler
    public Product handle(GetProductByIdQuery query) {
        return productRepository.findById(query.id())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }
}