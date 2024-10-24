package com.taller.produccion2.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.Objects;

@Entity()
@Table(name = "movie_items")
@Getter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class MovieItem extends BaseEntity{
    private String movieId;
    private String title;
    private int quantity;
    private BigDecimal price;
    private String imageUrl;
    @ManyToOne
    private ShoppingCart shoppingCart;
    public MovieItem(String id, String movieId, String title, int quantity, BigDecimal price, String imageUrl) {
        this.id = id;
        this.movieId = movieId;
        this.title = title;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
        this.price = price;
    }
    @PrePersist
    public void prePersist() {
        this.validate();
        this.calculateTotalPrice();
    }
    public void validate() {
        if (Objects.isNull(movieId) || movieId.isBlank()) {
            throw new IllegalArgumentException("El id de la pelicula es requerido");
        }
        if (Objects.isNull(title) || title.isBlank()) {
            throw new IllegalArgumentException("El título del producto es requerido");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad del producto debe ser mayor a 0");
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del producto debe ser mayor a 0");
        }
    }

    public void calculateTotalPrice() {
        this.price = this.price.multiply(BigDecimal.valueOf(this.quantity));
    }

    public void plusQuantity(int i) {
        this.quantity += i;
    }

    public void referenceShoppingCart(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void minusQuantity(int i) {
        this.quantity -= i;
    }
}
