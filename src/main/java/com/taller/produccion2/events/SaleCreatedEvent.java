package com.taller.produccion2.events;

import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.services.commands.impl.CommandSaleServiceImpl;
import org.springframework.context.ApplicationEvent;

public class SaleCreatedEvent extends ApplicationEvent {
    private final SaleDTO sale;
    public SaleCreatedEvent(SaleDTO entity, Object source) {
        super(source);
        this.sale = entity;
    }
    public SaleDTO sale() {
        return sale;
    }
}
