package com.taller.produccion2.services.commands.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.taller.produccion2.dtos.MovieItemDTO;
import com.taller.produccion2.dtos.SaleDTO;
import com.taller.produccion2.dtos.SaleRabbitDTO;
import com.taller.produccion2.events.SaleCreatedEvent;
import com.taller.produccion2.services.commands.SendToRabbitService;
import com.taller.produccion2.utils.UserLogged;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Service;

@Service
public class CommandSendToRabbitServiceImpl implements SendToRabbitService, ApplicationListener<SaleCreatedEvent> {
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final String queue;
    private final UserLogged userLogged;

    public CommandSendToRabbitServiceImpl(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper,
                                          @Value("${taller.queue}") String queue, UserLogged userLogged) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
        this.queue = queue;
        this.userLogged = userLogged;
    }

    @Override
    public void send(SaleDTO saleDTO) {
        try {
            String productSendBrokerDTO = this.generateStringDTO(saleDTO);
            rabbitTemplate.convertAndSend(queue, productSendBrokerDTO);
            rabbitTemplate.convertAndSend("queue.taller-sale-created2", productSendBrokerDTO);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private String generateStringDTO(SaleDTO saleDTO) throws JsonProcessingException {
        SaleRabbitDTO saleRabbitDTO = SaleRabbitDTO.builder()
            .name(this.userLogged.getName())
            .lastname(this.userLogged.getLastname())
            .email(this.userLogged.getEmail())
            .quantity(saleDTO.items().stream().mapToInt(MovieItemDTO::quantity).sum())
            .totalPrice(saleDTO.totalPrice())
            .items(saleDTO.items())
            .build();
        return objectMapper.writeValueAsString(saleRabbitDTO);
    }

    @Override
    public void onApplicationEvent(SaleCreatedEvent event) {
        send(event.sale());
    }
}
