package com.taller.produccion2.services.commands.impl;

import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.events.SaleCreatedEvent;
import com.taller.produccion2.repositories.JpaSaleRepository;
import com.taller.produccion2.services.commands.CommandSaleService;
import com.taller.produccion2.utils.Mapper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommandSaleServiceImpl implements CommandSaleService {
    private final JpaSaleRepository repository;
    private final Mapper mapper;
    private final ApplicationEventPublisher publisher;

    public CommandSaleServiceImpl(JpaSaleRepository repository,
                                  Mapper mapper,
                                  ApplicationEventPublisher publisher) {
        this.repository = repository;
        this.mapper = mapper;
        this.publisher = publisher;
    }

    @Override
    public void create(ShoppingCartDTO dto) {
        var entity = mapper.convertToSale(dto);
        repository.save(entity);
        this.publisher.publishEvent(new SaleCreatedEvent(mapper.convert(entity), this));
    }

}
