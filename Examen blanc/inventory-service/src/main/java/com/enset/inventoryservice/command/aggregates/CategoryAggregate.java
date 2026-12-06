package com.enset.inventoryservice.command.aggregates;

import com.enset.inventoryservice.commonapi.commands.CreateCategoryCommand;
import com.enset.inventoryservice.commonapi.events.CategoryCreatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class CategoryAggregate {

    @AggregateIdentifier
    private String categoryId;
    private String nom;
    private String description;

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        if (command.getNom() == null || command.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de la catégorie est obligatoire");
        }
        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getDescription()
        ));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.categoryId = event.getId();
        this.nom = event.getNom();
        this.description = event.getDescription();
    }
}