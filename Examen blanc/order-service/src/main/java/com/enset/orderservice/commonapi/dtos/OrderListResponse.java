package com.enset.orderservice.commonapi.dtos;

import com.enset.orderservice.query.entities.Order;
import java.util.List;

public record OrderListResponse(List<Order> orders) {}