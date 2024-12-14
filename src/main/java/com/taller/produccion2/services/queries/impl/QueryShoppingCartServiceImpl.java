package com.taller.produccion2.services.queries.impl;

import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.MovieItem;
import com.taller.produccion2.entities.Status;
import com.taller.produccion2.exceptions.ShoppingCartUnknownException;
import com.taller.produccion2.repositories.JpaShoppingCartRepository;
import com.taller.produccion2.services.queries.QueryShoppingCartService;
import com.taller.produccion2.utils.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class QueryShoppingCartServiceImpl implements QueryShoppingCartService {
    private final JpaShoppingCartRepository repository;
    private final Mapper mapper;

    public QueryShoppingCartServiceImpl(JpaShoppingCartRepository repository, Mapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public ShoppingCartDTO findById(String id) {
        return repository.findById(id).map(mapper::convert).orElseThrow(ShoppingCartUnknownException::new);
    }

    @Override
    public List<ShoppingCartDTO> findHistoryByUserId(String userId) {
        return repository.findAllByUserIdAndStatus(userId, Status.PENDING).stream().map(mapper::convert).toList();
    }

    @Override
    public int findAmountOfItemsInShoppingCartByUserId(String userId) {
        return repository.findByUserIdAndStatus(userId, Status.PENDING).map(cart -> cart.getMovieItems().stream().mapToInt(MovieItem::getQuantity).sum()).orElseThrow();
    }

    @Override
    public ShoppingCartDTO findByUserId(String id) {
        return repository.findByUserIdAndStatus(id, Status.PENDING).map(mapper::convert).orElseThrow(ShoppingCartUnknownException::new);
    }
}
