package com.taller.produccion2.services.commands;

import com.taller.produccion2.dtos.SaleDTO;

public interface SendToRabbitService {
    void send(SaleDTO saleDTO);
}
