package com.taller.produccion2.services.commands.impl;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.MovieItem;
import com.taller.produccion2.entities.ShoppingCart;
import com.taller.produccion2.entities.Status;
import com.taller.produccion2.events.SaleCreatedEvent;
import com.taller.produccion2.repositories.JpaShoppingCartRepository;
import com.taller.produccion2.services.commands.CommandShoppingCartService;
import com.taller.produccion2.utils.Mapper;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CommandShoppingCartServiceImpl implements CommandShoppingCartService, ApplicationListener<SaleCreatedEvent> {
    private final JpaShoppingCartRepository repository;
    private final Mapper mapper;

    public CommandShoppingCartServiceImpl(JpaShoppingCartRepository repository, Mapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void create(ShoppingCartDTO dto) {
        var entity = mapper.convert(dto);
        repository.save(entity);
    }

    @Override
    public void update(ShoppingCartDTO dto) {
        var entityInDB = repository.findById(dto.id()).orElseThrow();
        entityInDB.updateWith(mapper.convert(dto));
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }

    @Override
    public void addToCart(String userId, MovieItemDTO item) {
        repository.findByUserIdAndStatus(userId, Status.PENDING).ifPresentOrElse(
            shoppingCart -> {
                shoppingCart.addMovieItem(mapper.convert(item));
                repository.save(shoppingCart);
            },
            () -> {
                var shoppingCart = ShoppingCart.builder()
                    .userId(userId)
                    .movieItems(List.of(mapper.convert(item)))
                    .build();
                repository.save(shoppingCart);
            }
        );
    }

    @Override
    public void decrementMovieItemById(String id, MovieItemDTO productItemId) {
        var shoppingCart = repository.findById(id).orElseThrow();
        var movieItem = MovieItem.builder().id(productItemId.id()).build();
        shoppingCart.decreaseMovieItem(movieItem);

        repository.save(shoppingCart);
    }

    @Override
    public void increaseMovieItemById(String id, MovieItemDTO productItemId) {
        var shoppingCart = repository.findById(id).orElseThrow();
        var movieItem = MovieItem.builder().id(productItemId.id()).build();
        shoppingCart.incrementMovieItem(movieItem);
        repository.save(shoppingCart);
    }

    @Override
    public void deleteMovieItem(String id, MovieItemDTO productItemId) {
        var shoppingCart = repository.findById(id).orElseThrow();
        var movieItem = MovieItem.builder().id(productItemId.id()).build();
        shoppingCart.removeMovieItem(movieItem);
        repository.save(shoppingCart);
    }

    @Override
    public void onApplicationEvent(SaleCreatedEvent event) {
        var shoppingCart = repository.getReferenceByUserIdAndStatus(event.sale().userId(), Status.PENDING).orElseThrow();
        shoppingCart.complete();
    }
}
