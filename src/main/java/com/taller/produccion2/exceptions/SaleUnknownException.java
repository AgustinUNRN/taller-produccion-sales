package com.taller.produccion2.exceptions;

public class SaleUnknownException extends RuntimeException {
    public SaleUnknownException() {
        super("La venta no se encuentra");
    }
}
