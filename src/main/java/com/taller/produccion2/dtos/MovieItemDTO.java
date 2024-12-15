package com.taller.produccion2.dtos;

import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record MovieItemDTO(
    String id,
    String title,
    BigDecimal price,
    int quantity,
    String movieId,
    String imageUrl
) {
}
