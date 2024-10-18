package com.taller.produccion2.repositories;

import com.taller.produccion2.entities.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaShoppingCartRepository extends JpaRepository<ShoppingCart, String> {
    List<ShoppingCart> findAllByUserId(String userId);

    Optional<ShoppingCart> findByUserId(String userId);
}
