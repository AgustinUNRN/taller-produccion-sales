package com.taller.produccion2.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

public class ShoppingCartTest {
    @Test
    public void throwIllegal() {
        ShoppingCart shoppingCart = ShoppingCart.builder().id("1").movieItems(List.of()).build();
        //shoppingCart.prePersist();
        //throw illegalArgumentException to prepersist
        Assertions.assertThrows(IllegalArgumentException.class, shoppingCart::prePersist);
    }

    @Test
    public void preUpdate() {
        ShoppingCart shoppingCart = ShoppingCart.builder().id("1").userId("pepe").movieItems(List.of(
                MovieItem.builder().id("1").price(BigDecimal.valueOf(40)).quantity(2).build()
        )).build();
        shoppingCart.preUpdate();
        Assertions.assertEquals(80, shoppingCart.getPrice().intValue());
    }

    @Test
    public void decreaseProductItem() {
        ShoppingCart shoppingCart = ShoppingCart.builder().id("1").userId("pepe")
                .movieItems(List.of(MovieItem.builder().id("1").price(BigDecimal.valueOf(40)).quantity(2).build()
                )).build();
        shoppingCart.decreaseMovieItem(MovieItem.builder().id("1").quantity(2).build());
        Assertions.assertFalse(shoppingCart.getMovieItems().isEmpty());
        Assertions.assertEquals(1, shoppingCart.getMovieItems().get(0).getQuantity());
    }

    @Test
    public void increaseProductItem() {
        ShoppingCart shoppingCart = ShoppingCart.builder().id("1").userId("pepe")
                .movieItems(List.of(MovieItem.builder().id("1").price(BigDecimal.valueOf(40)).quantity(2).build()
                )).build();

        shoppingCart.incrementMovieItem(MovieItem.builder().id("1").quantity(1).build());
        Assertions.assertEquals(3, shoppingCart.getMovieItems().get(0).getQuantity());
    }

    @Test
    public void testConstructor() {
        ShoppingCart shoppingCart = new ShoppingCart("1", List.of(), "pepe", BigDecimal.valueOf(0));
        Assertions.assertEquals("1", shoppingCart.getId());
        Assertions.assertEquals("pepe", shoppingCart.getUserId());
        Assertions.assertEquals(BigDecimal.valueOf(0), shoppingCart.getPrice());
    }

    @Test
    public void testUpdateWith() {
        ShoppingCart shoppingCart = ShoppingCart.builder().id("1")
                .movieItems(List.of(MovieItem.builder().id("1").price(BigDecimal.valueOf(40)).quantity(2).build()
                )).userId("juan").build();
        ShoppingCart shoppingCart2 = ShoppingCart.builder().id("1").userId("pepe")
                .movieItems(List.of(MovieItem.builder().id("1").price(BigDecimal.valueOf(40)).quantity(2).build()
                )).build();
        shoppingCart.updateWith(shoppingCart2);
        Assertions.assertEquals("pepe", shoppingCart.getUserId());
        Assertions.assertEquals(80, shoppingCart.getPrice().intValue());
    }
}
