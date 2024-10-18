package com.taller.produccion2.dtos;

import java.util.List;

public record ShoppingCartDTO(
    String id,
    String userId,
    List<MovieItemDTO> productItems
) {
}
