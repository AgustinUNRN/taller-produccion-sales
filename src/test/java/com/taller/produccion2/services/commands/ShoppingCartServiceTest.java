package com.taller.produccion2.services.commands;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.MovieItem;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.entities.ShoppingCart;
import com.taller.produccion2.entities.Status;
import com.taller.produccion2.repositories.JpaSaleRepository;
import com.taller.produccion2.repositories.JpaShoppingCartRepository;
import com.taller.produccion2.services.commands.impl.CommandSaleServiceImpl;
import com.taller.produccion2.services.commands.impl.CommandShoppingCartServiceImpl;
import com.taller.produccion2.utils.Mapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class ShoppingCartServiceTest {

    private final CommandShoppingCartService commandService;

    private JpaShoppingCartRepository repository;

    private Mapper mapper;

    public ShoppingCartServiceTest() {
        repository = Mockito.mock(JpaShoppingCartRepository.class);
        mapper = Mockito.mock(Mapper.class);
        this.commandService = new CommandShoppingCartServiceImpl(
                repository,
                mapper
        );

    }

    @Test
    public void testCreateShoppingCart() {
        var shoppingCartDTO = ShoppingCartDTO.builder().build();
        var shoppingCart = ShoppingCart.builder()
                .movieItems(List.of(
                        MovieItem.builder().price(BigDecimal.valueOf(5)).quantity(13).build(),
                        MovieItem.builder().price(BigDecimal.valueOf(50)).quantity(2).build()
                ))
                .userId("1")
                .status(Status.PENDING)
                .build();
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(repository.save(shoppingCart)).thenReturn(shoppingCart);
        commandService.create(shoppingCartDTO);
        verify(repository).save(any());
    }

    @Test
    public void testUpdateShoppingCart() {
        var shoppingCartDTO = ShoppingCartDTO.builder().id("1").build();
        var shoppingCart = ShoppingCart.builder()
                .movieItems(List.of(
                        MovieItem.builder().price(BigDecimal.valueOf(5)).quantity(13).build(),
                        MovieItem.builder().price(BigDecimal.valueOf(50)).quantity(2).build()
                ))
                .userId("1")
                .status(Status.PENDING)
                .build();
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(repository.findById("1")).thenReturn(Optional.of(shoppingCart));
        when(repository.save(shoppingCart)).thenReturn(shoppingCart);
        commandService.update(shoppingCartDTO);
        verify(repository).findById("1");
    }

    @Test
    public void testDecrementProductItemById() {
        var shoppingCartDTO = ShoppingCartDTO.builder().build();
        var shoppingCart = ShoppingCart.builder()
                .movieItems(List.of(
                        MovieItem.builder().price(BigDecimal.valueOf(5)).quantity(44).id("1").build(),
                        MovieItem.builder().price(BigDecimal.valueOf(50)).quantity(2).id("2").build()
                ))
                .userId("1")
                .status(Status.PENDING)
                .build();
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(repository.save(shoppingCart)).thenReturn(shoppingCart);
        when(repository.findById("1")).thenReturn(Optional.of(shoppingCart));
        commandService.decrementMovieItemById("1", MovieItemDTO.builder().id("1").build());
        verify(repository).save(any());
    }

    @Test
    public void addToCartWithoutShoppingCart() {
        var shoppingCartDTO = ShoppingCartDTO.builder().build();
        var movieItem1 = MovieItem.builder()
                .id("1")
                .movieId("1")
                .price(BigDecimal.valueOf(5)).quantity(2).build();
        var movieItemDTO = MovieItemDTO.builder().
                movieId("1")
                .quantity(5).price(BigDecimal.valueOf(5)).id("1").build();
        var shoppingCart = ShoppingCart.builder()
                .movieItems(List.of(
                        movieItem1,
                        MovieItem.builder().price(BigDecimal.valueOf(50)).movieId("1").id("2").quantity(2).build()
                ))
                .userId("1")
                .status(Status.PENDING)
                .build();
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(mapper.convert(movieItem1)).thenReturn(movieItemDTO);
        when(mapper.convert(movieItemDTO)).thenReturn(movieItem1);
        when(repository.save(shoppingCart)).thenReturn(shoppingCart);
        commandService.addToCart("1", movieItemDTO);
        verify(repository).save(any());
    }

    @Test
    public void addToCartWithShoppingCart() {
        var shoppingCartDTO = ShoppingCartDTO.builder().build();
        var movieItem1 = MovieItem.builder().id("1").
                movieId("1").
                title("pepe").
                price(BigDecimal.valueOf(5)).quantity(1).build();
        var movieItemDTO = MovieItemDTO.builder().quantity(5).price(BigDecimal.valueOf(5))
                .movieId("1").
                id("1").build();
        var shoppingCart = ShoppingCart.builder()
                .movieItems(List.of(
                        movieItem1,
                        MovieItem.builder().
                                movieId("1").title("pepe").price(BigDecimal.valueOf(50)).id("2").quantity(2).build()
                ))
                .userId("1")
                .status(Status.PENDING)
                .build();
        when(repository.findByUserIdAndStatus("1", Status.PENDING)).thenReturn(java.util.Optional.of(shoppingCart));
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(mapper.convert(movieItem1)).thenReturn(movieItemDTO);
        when(mapper.convert(movieItemDTO)).thenReturn(movieItem1);
        when(repository.save(shoppingCart)).thenReturn(shoppingCart);
        commandService.addToCart("1", movieItemDTO);
        verify(repository).save(any());
    }

    @Test
    public void testIncreaseProductItemById() {
        var shoppingCartDTO = ShoppingCartDTO.builder().build();
        var shoppingCart = ShoppingCart.builder()
                .movieItems(List.of(
                        MovieItem.builder().price(BigDecimal.valueOf(5)).quantity(44).id("1").build(),
                        MovieItem.builder().price(BigDecimal.valueOf(50)).quantity(2).id("2").build()
                ))
                .userId("1")
                .status(Status.PENDING)
                .build();
        when(mapper.convert(shoppingCartDTO)).thenReturn(shoppingCart);
        when(repository.save(shoppingCart)).thenReturn(shoppingCart);
        when(repository.findById("1")).thenReturn(Optional.of(shoppingCart));
        commandService.increaseMovieItemById("1", MovieItemDTO.builder().id("1").build());
        verify(repository).save(any());
    }
}
