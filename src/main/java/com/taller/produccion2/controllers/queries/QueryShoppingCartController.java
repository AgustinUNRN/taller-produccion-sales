package com.taller.produccion2.controllers.queries;

import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.services.queries.QueryShoppingCartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/query-shopping-carts")
public class QueryShoppingCartController {
    private final QueryShoppingCartService queryShoppingCartService;

    public QueryShoppingCartController(QueryShoppingCartService queryShoppingCartService) {
        this.queryShoppingCartService = queryShoppingCartService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShoppingCartDTO> getShoppingCarts(@PathVariable String id) {
        return ResponseEntity.ok(queryShoppingCartService.findById(id));
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<ShoppingCartDTO> getByUserId(@PathVariable String id) {
        return ResponseEntity.ok(queryShoppingCartService.findByUserId(id));
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<ShoppingCartDTO>> getHistoryByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(queryShoppingCartService.findHistoryByUserId(userId));
    }
    @GetMapping("/items/count/{userId}")
    public ResponseEntity<Integer> getAmountOfItemsInShoppingCartByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(queryShoppingCartService.findAmountOfItemsInShoppingCartByUserId(userId));
    }

}
