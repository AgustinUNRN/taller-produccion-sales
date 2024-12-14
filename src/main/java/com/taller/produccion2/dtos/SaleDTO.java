package com.taller.produccion2.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record SaleDTO(
    String id,
    List<MovieItemDTO> items,
    String userId,
    BigDecimal totalPrice,
    String shoppingCartId,
    LocalDateTime createdOn

) {
}
