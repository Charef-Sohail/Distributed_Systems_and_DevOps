package com.enset.orderservice.command.aggregates;

import com.enset.orderservice.commonapi.commands.CreateOrderCommand;
import com.enset.orderservice.commonapi.commands.UpdateOrderStatusCommand;
import com.enset.orderservice.commonapi.dtos.OrderLineDTO;
import com.enset.orderservice.commonapi.enums.OrderStatus;
import com.enset.orderservice.commonapi.events.OrderCreatedEvent;
import com.enset.orderservice.commonapi.events.OrderStatusUpdatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDateTime;
import java.util.List;

@Aggregate
@NoArgsConstructor
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;
    private String customerId;
    private LocalDateTime dateCommande;
    private LocalDateTime dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private List<OrderLineDTO> orderLines;

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        if (command.getOrderLines() == null || command.getOrderLines().isEmpty()) {
            throw new IllegalArgumentException("Une commande doit contenir au moins une ligne de commande");
        }
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                command.getDateCommande(),
                command.getDateLivraison(),
                command.getAdresseLivraison(),
                OrderStatus.CREE,
                command.getOrderLines()
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getId();
        this.customerId = event.getCustomerId();
        this.dateCommande = event.getDateCommande();
        this.dateLivraison = event.getDateLivraison();
        this.adresseLivraison = event.getAdresseLivraison();
        this.statut = event.getStatut();
        this.orderLines = event.getOrderLines();
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {
        AggregateLifecycle.apply(new OrderStatusUpdatedEvent(this.orderId, command.getStatut()));
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {
        this.statut = event.getStatut();
    }
}