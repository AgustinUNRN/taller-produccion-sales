package com.taller.produccion2.repositories;

import com.taller.produccion2.entities.ShoppingCart;
import com.taller.produccion2.entities.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaShoppingCartRepository extends JpaRepository<ShoppingCart, String> {
    List<ShoppingCart> findAllByUserIdAndStatus(String userId, Status status);

    Optional<ShoppingCart> findByUserIdAndStatus(String userId, Status status);

    Optional<ShoppingCart> getReferenceByUserIdAndStatus(String s, Status status);
}
