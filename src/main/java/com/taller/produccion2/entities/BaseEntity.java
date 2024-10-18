package com.taller.produccion2.entities;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.UuidGenerator;

@MappedSuperclass
@SuperBuilder
@Getter
@NoArgsConstructor
@Setter
public class BaseEntity {
    @Id
    @UuidGenerator
    private String id;
}
