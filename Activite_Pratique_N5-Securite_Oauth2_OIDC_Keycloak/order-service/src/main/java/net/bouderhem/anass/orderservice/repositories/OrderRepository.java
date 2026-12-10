package net.bouderhem.anass.orderservice.repositories;

import net.bouderhem.anass.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
