package com.enset.inventoryservice.commonapi.dtos;

import com.enset.inventoryservice.query.entities.Product;
import java.util.List;

public record ProductListResponse(List<Product> products) {}