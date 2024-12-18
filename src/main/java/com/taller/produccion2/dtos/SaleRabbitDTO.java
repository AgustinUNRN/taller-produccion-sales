package com.taller.produccion2.dtos;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
@Builder
public record SaleRabbitDTO(
        String name,
        String email,
        String lastname,
        List<MovieItemDTO> items,
        BigDecimal totalPrice,
        int quantity
) {
}
