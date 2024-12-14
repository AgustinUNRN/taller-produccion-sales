package com.taller.produccion2.controllers.queries;

import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.Sale;
import com.taller.produccion2.services.queries.QuerySaleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/query-sales")
public class QuerySaleController {
    private final QuerySaleService queryService;

    public QuerySaleController(QuerySaleService queryService) {
        this.queryService = queryService;
    }
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<SaleDTO>> getHistoryByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(queryService.findHistoryByUserId(userId));
    }


}
