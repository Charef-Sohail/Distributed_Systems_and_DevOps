package com.enset.orderservice.query.handlers;

import com.enset.orderservice.commonapi.dtos.OrderListResponse;
import com.enset.orderservice.commonapi.events.OrderCreatedEvent;
import com.enset.orderservice.commonapi.events.OrderKafkaEvent;
import com.enset.orderservice.commonapi.events.OrderStatusUpdatedEvent;
import com.enset.orderservice.commonapi.queries.GetAllOrdersQuery;
import com.enset.orderservice.commonapi.queries.GetOrderByIdQuery;
import com.enset.orderservice.query.entities.Order;
import com.enset.orderservice.query.entities.OrderLine;
import com.enset.orderservice.query.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderEventHandler {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderKafkaEvent> kafkaTemplate;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        Order order = Order.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .dateCommande(event.getDateCommande())
                .dateLivraison(event.getDateLivraison())
                .adresseLivraison(event.getAdresseLivraison())
                .statut(event.getStatut())
                .build();

        List<OrderLine> lines = event.getOrderLines().stream()
                .map(dto -> OrderLine.builder()
                        .id(UUID.randomUUID().toString())
                        .productId(dto.productId())
                        .quantite(dto.quantite())
                        .prixUnitaire(dto.prixUnitaire())
                        .remise(dto.remise())
                        .order(order)
                        .build())
                .toList();

        order.setOrderLines(lines);
        orderRepository.save(order);

        // Calcul du montant total net et envoi vers Kafka pour le streaming temps réel (Q8)
        double totalAmount = lines.stream()
                .mapToDouble(l -> l.getQuantite() * l.getPrixUnitaire() * (1 - l.getRemise() / 100.0))
                .sum();

        kafkaTemplate.send(
                "orders-topic",
                order.getId(),
                new OrderKafkaEvent(order.getId(), order.getCustomerId(), totalAmount, System.currentTimeMillis())
        );
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        Order order = orderRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
        order.setStatut(event.getStatut());
        orderRepository.save(order);
    }

    @QueryHandler
    public OrderListResponse handle(GetAllOrdersQuery query) {
        return new OrderListResponse(orderRepository.findAll());
    }

    @QueryHandler
    public Order handle(GetOrderByIdQuery query) {
        return orderRepository.findById(query.id())
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
    }
}