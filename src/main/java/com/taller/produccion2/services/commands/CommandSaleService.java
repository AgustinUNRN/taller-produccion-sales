package com.taller.produccion2.services.commands;

import com.taller.produccion2.dtos.ShoppingCartDTO;

public interface CommandSaleService {
    void create(ShoppingCartDTO dto);
}
