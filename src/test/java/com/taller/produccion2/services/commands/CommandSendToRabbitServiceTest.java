package com.taller.produccion2.services.commands;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.entities.MovieItem;
import com.taller.produccion2.entities.ShoppingCart;
import com.taller.produccion2.entities.Status;
import com.taller.produccion2.events.SaleCreatedEvent;
import com.taller.produccion2.repositories.JpaShoppingCartRepository;
import com.taller.produccion2.services.commands.impl.CommandSendToRabbitServiceImpl;
import com.taller.produccion2.services.commands.impl.CommandShoppingCartServiceImpl;
import com.taller.produccion2.utils.Mapper;
import com.taller.produccion2.utils.UserLogged;
import org.apache.catalina.User;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class CommandSendToRabbitServiceTest {
    private final CommandSendToRabbitServiceImpl service;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final UserLogged userLogged;
    public CommandSendToRabbitServiceTest() {
        this.rabbitTemplate = Mockito.mock(RabbitTemplate.class);
        this.objectMapper = Mockito.mock(ObjectMapper.class);
        this.userLogged = Mockito.mock(UserLogged.class);
        this.service = new CommandSendToRabbitServiceImpl(
                rabbitTemplate,
            objectMapper,"", userLogged
        );

    }

    @Test
    public void sendToRabbit() throws JsonProcessingException {
        var saleDTo = SaleDTO.builder()
                .items(List.of(MovieItemDTO.builder().quantity(1).build()))
                .totalPrice(BigDecimal.ONE)
                .build();
        var saleCreatedEvent = new SaleCreatedEvent(saleDTo, this);
        service.onApplicationEvent(saleCreatedEvent);
        when(userLogged.getName()).thenReturn("name");
        when(userLogged.getLastname()).thenReturn("lastname");
        when(userLogged.getEmail()).thenReturn("email");
        when(objectMapper.writeValueAsString(any())).thenReturn("json");
    }
}
