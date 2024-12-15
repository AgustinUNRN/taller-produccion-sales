package com.taller.produccion2.services.queries;

import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.entities.Status;
import com.taller.produccion2.exceptions.SaleUnknownException;
import com.taller.produccion2.exceptions.ShoppingCartUnknownException;
import com.taller.produccion2.repositories.JpaSaleRepository;
import com.taller.produccion2.services.queries.impl.QuerySaleServiceImpl;
import com.taller.produccion2.utils.Mapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import static org.mockito.Mockito.when;

public class QuerySaleServiceTest {
    private final QuerySaleServiceImpl querySaleService;
    private final JpaSaleRepository repository;
    private final Mapper mapper;

    public QuerySaleServiceTest() {
        repository = Mockito.mock(JpaSaleRepository.class);
        mapper = Mockito.mock(Mapper.class);
        this.querySaleService = new QuerySaleServiceImpl(
                repository,
                mapper
        );
    }

    @Test
    public void testFindById() {
        var saleDTO = SaleDTO.builder().id("1").createdOn(LocalDateTime.now()).build();
        var sale = Sale.builder().id("1").createdOn(LocalDateTime.now()).build();
        when(repository.findById("1")).thenReturn(java.util.Optional.of(sale));
        when(mapper.convert(sale)).thenReturn(saleDTO);
        querySaleService.findById("1");
        Mockito.verify(repository).findById("1");
    }
    @Test
    public void findHistoryByUserId() {
        var saleDTO = SaleDTO.builder().id("1").createdOn(LocalDateTime.now()).build();
        var sale = Sale.builder().id("1").createdOn(LocalDateTime.now()).build();
        when(repository.findAllByUserId("1")).thenReturn(java.util.List.of(sale));
        when(mapper.convert(sale)).thenReturn(saleDTO);
        querySaleService.findHistoryByUserId("1");
        Mockito.verify(repository).findAllByUserId("1");
    }
    @Test
    public void findByUserId() {
        var saleDTO = SaleDTO.builder().id("1").createdOn(LocalDateTime.now()).build();
        var sale = Sale.builder().id("1").createdOn(LocalDateTime.now()).build();
        when(repository.findByUserId("1")).thenReturn(java.util.Optional.of(sale));
        when(mapper.convert(sale)).thenReturn(saleDTO);
        querySaleService.findByUserId("1");
        Mockito.verify(repository).findByUserId("1");
    }
    @Test
    public void throwBadRequestExceptionWhenShoppingCartNotFound() {
        when(repository.findById("1")).thenReturn(java.util.Optional.empty());
        Assertions.assertThrows(SaleUnknownException.class, () -> querySaleService.findByUserId("1"));
    }
}
