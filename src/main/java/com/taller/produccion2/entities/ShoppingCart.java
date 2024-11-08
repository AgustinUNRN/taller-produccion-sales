package com.taller.produccion2.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Entity()
@Table(name = "shopping_carts")
@Getter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class ShoppingCart extends BaseEntity{
    @OneToMany(mappedBy = "shoppingCart",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MovieItem> movieItems;
    private String userId;
    private Status status;
    private BigDecimal price;
    public ShoppingCart(String id, List<MovieItem> movieItems, String userId, BigDecimal price) {
        this.movieItems = movieItems;
        this.userId = userId;
        this.status = Status.PENDING;
        this.id = id;
        this.price = price;
    }
    @PrePersist
    public void prePersist() {
        this.validate();
        this.status = Status.PENDING;
        this.movieItems.forEach(MovieItem::validate);
        this.movieItems.forEach(r->r.referenceShoppingCart(this));
        this.movieItems.forEach(MovieItem::calculateTotalPrice);
        this.price = this.movieItems.stream().map(MovieItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    @PreUpdate
    public void preUpdate() {
        this.validate();
        this.movieItems.forEach(MovieItem::validate);
        this.movieItems.forEach(r->r.referenceShoppingCart(this));
    }

    private void validate() {
        if (Objects.isNull(userId) || this.userId.isBlank()) {
            throw new IllegalArgumentException("El usuario es requerido");
        }
        if(Objects.isNull(movieItems) || movieItems.isEmpty()) {
            throw new IllegalArgumentException("El carrito de compras debe tener al menos un producto");
        }
        this.movieItems.forEach(MovieItem::validate);
    }

    public void updateWith(ShoppingCart convert) {
        this.userId = convert.userId;
        this.movieItems = convert.movieItems;
        this.price = this.movieItems.stream().map(MovieItem::calculateTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

    }

    public void addMovieItem(MovieItem convert) {
        if(this.existsMovieItem(convert)) {
            this.movieItems.stream()
                .filter(movieItem -> movieItem.getMovieId().equals(convert.getMovieId()))
                .findFirst()
                .ifPresent(movieItem -> movieItem.plusQuantity(convert.getQuantity()));
        }
        else{
            this.movieItems.add(convert);
        }

        this.movieItems.forEach(MovieItem::validate);
        this.price = this.movieItems.stream().map(MovieItem::calculateTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        this.movieItems.forEach(r->r.referenceShoppingCart(this));

    }

    private boolean existsMovieItem(MovieItem convert) {
        return this.movieItems.stream().anyMatch(movieItem -> movieItem.getMovieId().equals(convert.getMovieId()));
    }

    public void removeMovieItem(MovieItem movieItem) {
        this.movieItems.removeIf(item -> item.getId().equals(movieItem.getId()));
        }

    public void decreaseMovieItem(MovieItem movieItem) {
        this.movieItems.stream()
            .filter(item -> item.getId().equals(movieItem.getId()))
            .findFirst()
            .ifPresent(item -> {
                item.minusQuantity(1);
                if(item.getQuantity() == 0) {
                    this.removeMovieItem(item);
                }
            });
        this.price = this.movieItems.stream().map(MovieItem::calculateTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

    }

    public void incrementMovieItem(MovieItem movieItem) {
        this.movieItems.stream()
            .filter(item -> item.getId().equals(movieItem.getId()))
            .findFirst()
            .ifPresent(item -> item.plusQuantity(1));
        this.price = this.movieItems.stream().map(MovieItem::calculateTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

    }
}
