package com.taller.produccion2.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.Objects;

@Entity()
@Table(name = "shopping_carts")
@Getter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class ShoppingCart extends BaseEntity{

    @OneToMany(mappedBy = "shoppingCart",cascade = CascadeType.ALL)
    private List<MovieItem> movieItems;
    private String userId;
    private Status status;
    @PrePersist
    public void prePersist() {
        this.validate();
        this.movieItems.forEach(MovieItem::validate);
        this.movieItems.forEach(MovieItem::calculateTotalPrice);
    }
    @PreUpdate
    public void preUpdate() {
        this.validate();
        this.movieItems.forEach(MovieItem::validate);
        this.movieItems.forEach(MovieItem::calculateTotalPrice);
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

    }

    public void addMovieItem(MovieItem convert) {
        this.movieItems.add(convert);
        this.movieItems.forEach(MovieItem::validate);
        this.movieItems.forEach(MovieItem::calculateTotalPrice);
    }
}
