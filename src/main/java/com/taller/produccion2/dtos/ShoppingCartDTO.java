package com.taller.produccion2.dtos;

import com.taller.produccion2.entities.Status;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
@Builder
public record ShoppingCartDTO(
    String id,
    String userId,
    List<MovieItemDTO> movieItems,
    Status status,
    BigDecimal price

) {
}
