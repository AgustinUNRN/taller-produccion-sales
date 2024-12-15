package com.taller.produccion2.services.commands;

import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.repositories.JpaSaleRepository;
import com.taller.produccion2.services.commands.impl.CommandSaleServiceImpl;
import com.taller.produccion2.utils.Mapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class SaleServiceTest {

    private final CommandSaleService commandService;

    private JpaSaleRepository repository;

    private Mapper mapper;

    private ApplicationEventPublisher publisher;

    public SaleServiceTest() {
        repository = Mockito.mock(JpaSaleRepository.class);
        mapper = Mockito.mock(Mapper.class);
        publisher = Mockito.mock(ApplicationEventPublisher.class);
        this.commandService = new CommandSaleServiceImpl(
                repository,
                mapper,
                publisher
        );

    }

    @Test
    public void testCreateSale() {
        var shoppingCartDTO = ShoppingCartDTO.builder().build();
        when(mapper.convertToSale(any())).thenReturn(new Sale());
        when(repository.save(any())).thenReturn(new Sale());
        commandService.create(shoppingCartDTO);
        verify(repository).save(any());
    }



}
