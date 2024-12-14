package com.taller.produccion2.services.queries.impl;

import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.exceptions.SaleUnknownException;
import com.taller.produccion2.repositories.JpaSaleRepository;
import com.taller.produccion2.services.queries.QuerySaleService;
import com.taller.produccion2.utils.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class QuerySaleServiceImpl implements QuerySaleService {
    private final JpaSaleRepository repository;
    private final Mapper mapper;

    public QuerySaleServiceImpl(JpaSaleRepository repository, Mapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public SaleDTO findById(String id) {
        return repository.findById(id).map(mapper::convert).orElseThrow(SaleUnknownException::new);
    }

    @Override
    public List<SaleDTO> findHistoryByUserId(String userId) {
        return repository.findAllByUserId(userId).stream().map(mapper::convert).toList();
    }

    @Override
    public SaleDTO findByUserId(String id) {
        return repository.findByUserId(id).map(mapper::convert).orElseThrow(SaleUnknownException::new);
    }

}
