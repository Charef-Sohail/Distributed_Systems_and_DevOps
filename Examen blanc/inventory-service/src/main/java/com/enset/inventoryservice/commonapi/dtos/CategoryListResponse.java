package com.enset.inventoryservice.commonapi.dtos;

import com.enset.inventoryservice.query.entities.Category;
import java.util.List;

public record CategoryListResponse(List<Category> categories) {}