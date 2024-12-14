package com.taller.produccion2.repositories;

import com.taller.produccion2.entities.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.nio.channels.FileChannel;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface JpaSaleRepository extends JpaRepository<Sale, String> {
    Optional<Sale> findByUserId(String id);

    List<Sale> findAllByUserId(String userId);
}
