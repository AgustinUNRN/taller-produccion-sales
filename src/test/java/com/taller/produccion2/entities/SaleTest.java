package com.taller.produccion2.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class SaleTest {
    @Test
    public void throwIllegal() {
        Sale sale = Sale.builder().id("1").items(List.of()).build();
        //sale.prePersist();
        //throw illegalArgumentException to prepersist
        Assertions.assertThrows(IllegalArgumentException.class, sale::prePersist);
    }
    @Test
    public void preUpdate() {
        Sale sale = Sale.builder().id("1").items(List.of()).build();
        sale.preUpdate();
        //preice is 0
        Assertions.assertEquals(0, sale.getTotalPrice().intValue());
    }
}
