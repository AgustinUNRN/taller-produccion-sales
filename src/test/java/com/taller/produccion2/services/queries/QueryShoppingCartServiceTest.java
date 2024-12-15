package com.taller.produccion2.services.queries;

import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.entities.ShoppingCart;
import com.taller.produccion2.entities.Status;
import com.taller.produccion2.exceptions.ShoppingCartUnknownException;
import com.taller.produccion2.repositories.JpaSaleRepository;
import com.taller.produccion2.repositories.JpaShoppingCartRepository;
import com.taller.produccion2.services.queries.impl.QuerySaleServiceImpl;
import com.taller.produccion2.services.queries.impl.QueryShoppingCartServiceImpl;
import com.taller.produccion2.utils.Mapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;

public class QueryShoppingCartServiceTest {
    private final QueryShoppingCartServiceImpl queryService;
    private final JpaShoppingCartRepository repository;
    private final Mapper mapper;

    public QueryShoppingCartServiceTest() {
        repository = Mockito.mock(JpaShoppingCartRepository.class);
        mapper = Mockito.mock(Mapper.class);
        this.queryService = new QueryShoppingCartServiceImpl(
                repository,
                mapper
        );
    }

    @Test
    public void testFindById() {
        var shoppingCartDTO = ShoppingCartDTO.builder().id("1").build();
        var shoppingCart = ShoppingCart.builder().id("1").build();
        when(repository.findById("1")).thenReturn(java.util.Optional.of(shoppingCart));
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(mapper.convert(shoppingCart)).thenReturn(shoppingCartDTO);
        queryService.findById("1");
        Mockito.verify(repository).findById("1");

    }

    @Test
    public void findAmountOfItemsInShoppingCartByUserId() {
        var shoppingCart = ShoppingCart.builder().id("1").movieItems(List.of()).build();
        when(repository.findByUserIdAndStatus("1", Status.PENDING)).thenReturn(java.util.Optional.of(shoppingCart));
        queryService.findAmountOfItemsInShoppingCartByUserId("1");
        Mockito.verify(repository).findByUserIdAndStatus("1", Status.PENDING);
    }

    @Test
    public void findByUserId() {
        var shoppingCartDTO = ShoppingCartDTO.builder().id("1").build();
        var shoppingCart = ShoppingCart.builder().id("1").build();
        when(repository.findByUserIdAndStatus("1", Status.PENDING)).thenReturn(java.util.Optional.of(shoppingCart));
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(mapper.convert(shoppingCart)).thenReturn(shoppingCartDTO);
        queryService.findByUserId("1");
        Mockito.verify(repository).findByUserIdAndStatus("1", Status.PENDING);
    }

    @Test
    public void throwBadRequestExceptionWhenShoppingCartNotFound() {
        when(repository.findByUserIdAndStatus("1", Status.PENDING)).thenReturn(java.util.Optional.empty());
        Assertions.assertThrows(ShoppingCartUnknownException.class, () -> queryService.findByUserId("1"));
    }
}
