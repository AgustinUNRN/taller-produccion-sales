package com.taller.produccion2.controllers.commands;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.services.commands.CommandShoppingCartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/command-shopping-carts")
public class CommandShoppingCartController {
    private final CommandShoppingCartService shoppingCartService;

    public CommandShoppingCartController(CommandShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody ShoppingCartDTO dto) {
        shoppingCartService.create(dto);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody ShoppingCartDTO dto) {
        shoppingCartService.update(dto);
        return ResponseEntity.ok().build();
    }
    @PutMapping("{id}/items/decrease/")
    public ResponseEntity<Void> decrementOfProductItemById(@PathVariable String id, @RequestBody MovieItemDTO productItemId) {
        shoppingCartService.decrementMovieItemById(id, productItemId);
        return ResponseEntity.ok().build();
    }
    @PutMapping("{id}/items/increase/")
    public ResponseEntity<Void> increase(@PathVariable String id, @RequestBody MovieItemDTO productItemId) {
        shoppingCartService.increaseMovieItemById(id, productItemId);
        return ResponseEntity.ok().build();
    }
    @PutMapping("{id}/items/delete/")
    public ResponseEntity<Void> deleteMovieItem(@PathVariable String id, @RequestBody MovieItemDTO productItemId) {
        shoppingCartService.deleteMovieItem(id, productItemId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        shoppingCartService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/items/{userId}")
    public ResponseEntity<Void> addToCart(@PathVariable String userId, @RequestBody MovieItemDTO item) {
        shoppingCartService.addToCart(userId, item);
        return ResponseEntity.ok().build();
    }
}
