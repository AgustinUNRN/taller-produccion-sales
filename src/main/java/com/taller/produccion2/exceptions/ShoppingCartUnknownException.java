package com.taller.produccion2.exceptions;

public class ShoppingCartUnknownException extends BadRequestException{
    public ShoppingCartUnknownException() {
        super("El carrito de compras no se encontró");
    }
}
