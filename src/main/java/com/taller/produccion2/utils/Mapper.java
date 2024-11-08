package com.taller.produccion2.utils;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.MovieItem;
import com.taller.produccion2.entities.ShoppingCart;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapping;

@org.mapstruct.Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface Mapper {

    ShoppingCart convert(ShoppingCartDTO shoppingCartDTO);

    default ShoppingCartDTO convert(ShoppingCart shoppingCart) {
        return new ShoppingCartDTO(
                shoppingCart.getId(),
                shoppingCart.getUserId(),
                shoppingCart.getMovieItems().stream().map(this::convert).toList(),
                shoppingCart.getStatus(),
                shoppingCart.getPrice()
        );
    }

    MovieItem convert(MovieItemDTO item);

    default MovieItemDTO convert(MovieItem item) {
        return new MovieItemDTO(
                item.getId(),
                item.getTitle(),
                item.getPrice(),
                item.getQuantity(),
                item.getMovieId(),
                item.getImageUrl()
        );
    }
}
