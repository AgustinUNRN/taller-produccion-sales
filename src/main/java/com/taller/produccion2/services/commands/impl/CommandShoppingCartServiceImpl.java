package com.taller.produccion2.services.commands.impl;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.ShoppingCart;
import com.taller.produccion2.repositories.JpaShoppingCartRepository;
import com.taller.produccion2.services.commands.CommandShoppingCartService;
import com.taller.produccion2.utils.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CommandShoppingCartServiceImpl implements CommandShoppingCartService {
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
        var entity = repository.findByUserId(userId).orElseGet(() -> {
            var newEntity = ShoppingCart.builder().userId(userId).movieItems(List.of(mapper.convert(item))).build();
            return repository.save(newEntity);
        });
        entity.addMovieItem(mapper.convert(item));
    }
}
