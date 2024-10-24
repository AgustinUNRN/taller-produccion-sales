package com.taller.produccion2.services.commands;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;

public interface CommandShoppingCartService {
    void create(ShoppingCartDTO dto);
    void update(ShoppingCartDTO dto);
    void delete(String id);

    void addToCart(String userId, MovieItemDTO item);

    void decrementMovieItemById(String id, MovieItemDTO productItemId);

    void increaseMovieItemById(String id, MovieItemDTO productItemId);

    void deleteMovieItem(String id, MovieItemDTO productItemId);
}
