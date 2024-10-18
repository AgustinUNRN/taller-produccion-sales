package com.taller.produccion2.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.Objects;

@Entity()
@Table(name = "movie_items")
@Getter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class MovieItem extends BaseEntity{
    private String movieId;
    private String title;
    private int quantity;
    private BigDecimal price;
    @ManyToOne
    private ShoppingCart shoppingCart;

    public void validate() {
        if (Objects.isNull(movieId) || movieId.isBlank()) {
            throw new IllegalArgumentException("El id de la pelicula es requerido");
        }
        if (Objects.isNull(title) || title.isBlank()) {
            throw new IllegalArgumentException("El título del producto es requerido");
        }
        if (Objects.isNull(quantity) || quantity <= 0) {
            throw new IllegalArgumentException("La cantidad del producto debe ser mayor a 0");
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del producto debe ser mayor a 0");
        }
    }

    public void calculateTotalPrice() {
        this.price = this.price.multiply(BigDecimal.valueOf(this.quantity));
    }
}
