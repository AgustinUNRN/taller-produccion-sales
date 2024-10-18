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
    ShoppingCartDTO convert(ShoppingCart shoppingCart);
    @Mapping(target = "title", source = "title")
    MovieItem convert(MovieItemDTO item);
    @Mapping(target = "title", source = "title")
    MovieItemDTO convert(MovieItem item);
}
