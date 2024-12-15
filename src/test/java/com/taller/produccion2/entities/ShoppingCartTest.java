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
}
