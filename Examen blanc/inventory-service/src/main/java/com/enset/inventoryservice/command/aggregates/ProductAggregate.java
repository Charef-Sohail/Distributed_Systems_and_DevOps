package com.enset.inventoryservice.command.aggregates;

import com.enset.inventoryservice.commonapi.commands.CreateProductCommand;
import com.enset.inventoryservice.commonapi.commands.UpdateProductStockCommand;
import com.enset.inventoryservice.commonapi.enums.ProductState;
import com.enset.inventoryservice.commonapi.events.ProductCreatedEvent;
import com.enset.inventoryservice.commonapi.events.ProductStockUpdatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class ProductAggregate {

    @AggregateIdentifier
    private String productId;
    private String nom;
    private double prix;
    private int quantiteStock;
    private ProductState etat;
    private String categoryId;

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.getPrix() < 0 || command.getQuantiteStock() < 0) {
            throw new IllegalArgumentException("Prix et stock doivent être positifs");
        }
        ProductState initialEtat = command.getEtat() != null
                ? command.getEtat()
                : (command.getQuantiteStock() > 0 ? ProductState.DISPONIBLE : ProductState.RUPTURE);

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrix(),
                command.getQuantiteStock(),
                initialEtat,
                command.getCategoryId()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.productId = event.getId();
        this.nom = event.getNom();
        this.prix = event.getPrix();
        this.quantiteStock = event.getQuantiteStock();
        this.etat = event.getEtat();
        this.categoryId = event.getCategoryId();
    }

    @CommandHandler
    public void handle(UpdateProductStockCommand command) {
        if (this.quantiteStock < command.getQuantiteCommandee()) {
            throw new IllegalStateException("Stock insuffisant pour le produit " + this.productId);
        }
        int newStock = this.quantiteStock - command.getQuantiteCommandee();
        ProductState newEtat = newStock == 0 ? ProductState.RUPTURE : this.etat;
        AggregateLifecycle.apply(new ProductStockUpdatedEvent(this.productId, newStock, newEtat));
    }

    @EventSourcingHandler
    public void on(ProductStockUpdatedEvent event) {
        this.quantiteStock = event.getNouvelleQuantite();
        this.etat = event.getNouvelEtat();
    }
}