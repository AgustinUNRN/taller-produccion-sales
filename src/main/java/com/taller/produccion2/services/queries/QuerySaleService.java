package com.taller.produccion2.services.queries;

import com.taller.produccion2.dtos.SaleDTO;

import java.util.List;

public interface QuerySaleService {
    SaleDTO findById(String id);

    List<SaleDTO> findHistoryByUserId(String userId);

    SaleDTO findByUserId(String id);
}
