package com.enset.customerservice.query.handlers;

import com.enset.customerservice.commonapi.dtos.CustomerListResponse;
import lombok.RequiredArgsConstructor;
import com.enset.customerservice.commonapi.events.CustomerCreatedEvent;
import com.enset.customerservice.commonapi.events.CustomerUpdatedEvent;
import com.enset.customerservice.commonapi.queries.GetAllCustomersQuery;
import com.enset.customerservice.commonapi.queries.GetCustomerByIdQuery;
import com.enset.customerservice.query.entities.Customer;
import com.enset.customerservice.query.repositories.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        Customer customer = Customer.builder()
                .id(event.getId())
                .nom(event.getNom())
                .adresse(event.getAdresse())
                .email(event.getEmail())
                .telephone(event.getTelephone())
                .build();
        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        Customer customer = customerRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
        customer.setNom(event.getNom());
        customer.setAdresse(event.getAdresse());
        customer.setEmail(event.getEmail());
        customer.setTelephone(event.getTelephone());
        customerRepository.save(customer);
    }

    @QueryHandler
    public CustomerListResponse handle(GetAllCustomersQuery query) {
        return new CustomerListResponse(customerRepository.findAll());
    }

    @QueryHandler
    public Customer handle(GetCustomerByIdQuery query) {
        return customerRepository.findById(query.id())
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }
}