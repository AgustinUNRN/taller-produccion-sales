package com.taller.produccion2.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "sales")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Sale {
    @Id
    @UuidGenerator
    private String id;
    private String userId;
    @ManyToMany
    private List<MovieItem> items;
    private BigDecimal totalPrice;
    private LocalDateTime createdOn;
    private String shoppingCartId;
    @PrePersist
    public void prePersist() {
        this.createdOn = LocalDateTime.now();
        this.totalPrice = this.calculateTotalPrice();
        if (Objects.isNull(this.userId)) {
            throw new IllegalArgumentException("El id del usuario es requerido");
        }
    }
    @PreUpdate
    public void preUpdate() {
        this.totalPrice = this.calculateTotalPrice();
    }
    private BigDecimal calculateTotalPrice() {
        return this.items.stream()
            .map(MovieItem::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
