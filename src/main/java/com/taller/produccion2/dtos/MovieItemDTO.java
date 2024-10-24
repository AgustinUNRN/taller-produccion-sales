package com.taller.produccion2.dtos;

import java.math.BigDecimal;

public record MovieItemDTO(
    String id,
    String title,
    BigDecimal price,
    int quantity,
    String movieId,
    String imageUrl
) {
}
