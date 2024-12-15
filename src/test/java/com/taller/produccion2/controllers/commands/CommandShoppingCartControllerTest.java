package com.taller.produccion2.controllers.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.services.commands.CommandSaleService;
import com.taller.produccion2.services.commands.CommandShoppingCartService;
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

public class CommandShoppingCartControllerTest {

    static String RESOURCE_API = "/command-shopping-carts";
    private MockMvc mockMvc;
    private final CommandShoppingCartService service;
    private final CommandShoppingCartController controller;

    public CommandShoppingCartControllerTest() {
        this.service = Mockito.mock(CommandShoppingCartService.class);
        this.controller = new CommandShoppingCartController(service);
    }

    @BeforeEach
    public void setUp() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .addPlaceholderValue("client.url", "http://localhost:4200")
                .build();
    }

    @Test
    @DisplayName("Debe crear una compra exitosamente")
    public void createPurchaseTest() throws Exception {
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
    @Test
    @DisplayName("Debe crear una compra exitosamente")
    public void updateShoppingCart() throws Exception {
        service.create(Mockito.any(ShoppingCartDTO.class));
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .put(RESOURCE_API)
                .content(mapper.writeValueAsString(ShoppingCartDTO.builder().build()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);

        mockMvc
                .perform(request)
                .andExpect(status().isNoContent())
                .andDo(MockMvcResultHandlers.print());
    }
    @Test
    @DisplayName("Debe crear una compra exitosamente")
    public void increaseShoppingCart() throws Exception {
        service.create(Mockito.any(ShoppingCartDTO.class));
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .put(RESOURCE_API + "/{id}/items/decrease","1")
                .content(mapper.writeValueAsString(ShoppingCartDTO.builder().build()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);
        mockMvc
                .perform(request)
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
    }@Test
    @DisplayName("Debe eliminar un item de compra  exitosamente")
    public void deleteMovieItem() throws Exception {
        service.create(Mockito.any(ShoppingCartDTO.class));
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .put(RESOURCE_API + "/{id}/items/delete","1")
                .content(mapper.writeValueAsString(ShoppingCartDTO.builder().build()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);
        mockMvc
                .perform(request)
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
    }
}


