package com.enset.customerservice.commonapi.dtos;

import com.enset.customerservice.query.entities.Customer;
import java.util.List;

public record CustomerListResponse(List<Customer> customers) {}
