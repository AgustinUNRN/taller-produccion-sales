package com.taller.produccion2.controllers.commands;

import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.services.commands.CommandSaleService;
import com.taller.produccion2.services.commands.CommandShoppingCartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/command-sales")
public class CommandSaleController {
    private final CommandSaleService commandService;

    public CommandSaleController(CommandSaleService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody ShoppingCartDTO dto) {
        commandService.create(dto);
        return ResponseEntity.ok().build();
    }

}
