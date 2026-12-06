package com.enset.customerservice.query.controllers;

import com.enset.customerservice.commonapi.dtos.CustomerListResponse;
import lombok.RequiredArgsConstructor;
import com.enset.customerservice.commonapi.queries.GetAllCustomersQuery;
import com.enset.customerservice.commonapi.queries.GetCustomerByIdQuery;
import com.enset.customerservice.query.entities.Customer;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
@RequiredArgsConstructor
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Customer>> getAllCustomers() {
        return queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.instanceOf(CustomerListResponse.class)
        ).thenApply(CustomerListResponse::customers);
    }

    @GetMapping("/{id}")
    public CompletableFuture<Customer> getCustomerById(@PathVariable String id) {
        return queryGateway.query(new GetCustomerByIdQuery(id), ResponseTypes.instanceOf(Customer.class));
    }
}