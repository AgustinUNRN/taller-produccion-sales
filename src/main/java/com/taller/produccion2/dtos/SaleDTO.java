package com.taller.produccion2.dtos;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Builder
public record SaleDTO(
    String id,
    List<MovieItemDTO> items,
    String userId,
    BigDecimal totalPrice,
    String shoppingCartId,
    LocalDateTime createdOn

) {
}
