package com.taller.produccion2.controllers.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.services.commands.CommandSaleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class CommandSaleControllerTest {

    static String RESOURCE_API = "/command-sales";
    private MockMvc mockMvc;
    private final CommandSaleService service;
    private final CommandSaleController controller;

    public CommandSaleControllerTest() {
        this.service = Mockito.mock(CommandSaleService.class);
        this.controller = new CommandSaleController(service);
    }

    @BeforeEach
    public void setUp() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .addPlaceholderValue("client.url", "http://localhost:4200")
                .build();
    }

    @Test
    @DisplayName("Debe crear una venta exitosamente")
    public void createSaleTest() throws Exception {
        service.create(Mockito.any(ShoppingCartDTO.class));
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .post(RESOURCE_API)
                .content(mapper.writeValueAsString(ShoppingCartDTO.builder().build()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc
                .perform(request)
                .andExpect(status().isCreated())
                .andDo(MockMvcResultHandlers.print());

    }
}


