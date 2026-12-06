package com.enset.orderservice.query.repositories;

import com.enset.orderservice.query.entities.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<OrderLine, String> {}