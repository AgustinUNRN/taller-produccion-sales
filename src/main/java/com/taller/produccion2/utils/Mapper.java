package com.taller.produccion2.utils;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.MovieItem;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.entities.ShoppingCart;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapping;

import java.util.List;

@org.mapstruct.Mapper(componentModel = "spring")
public interface Mapper {

    ShoppingCart convert(ShoppingCartDTO shoppingCartDTO);

    default Sale convertToSale(ShoppingCartDTO dto) {
        return new Sale(null, dto.userId(), dto.movieItems().stream().map(this::convert).toList(), dto.price(), null, dto.id());
    }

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


    default SaleDTO convert(Sale sale) {
        return new SaleDTO(
            sale.getId(),
            sale.getItems().stream().map(this::convert).toList(),
            sale.getUserId(),
            sale.getTotalPrice(),
            sale.getShoppingCartId(),
            sale.getCreatedOn()
        );
    }
}
