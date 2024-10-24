package com.taller.produccion2.services.queries;

import com.taller.produccion2.dtos.ShoppingCartDTO;

import java.util.List;

public interface QueryShoppingCartService {
    ShoppingCartDTO findById(String id);

    List<ShoppingCartDTO> findHistoryByUserId(String userId);

    int findAmountOfItemsInShoppingCartByUserId(String userId);

    ShoppingCartDTO findByUserId(String id);
}
