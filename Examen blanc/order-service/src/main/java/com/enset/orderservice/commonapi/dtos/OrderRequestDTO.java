package com.enset.orderservice.commonapi.dtos;

import java.time.LocalDateTime;
import java.util.List;

public record OrderRequestDTO(
        String customerId,
        LocalDateTime dateLivraison,
        String adresseLivraison,
        List<OrderLineDTO> orderLines
) {}