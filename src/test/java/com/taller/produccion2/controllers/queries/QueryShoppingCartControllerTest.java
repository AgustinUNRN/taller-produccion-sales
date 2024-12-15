package com.taller.produccion2.controllers.queries;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.taller.produccion2.dtos.ShoppingCartDTO;
import com.taller.produccion2.services.queries.QueryShoppingCartService;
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

public class QueryShoppingCartControllerTest {
    static String RESOURCE_API = "/query-shopping-carts";
    private MockMvc mockMvc;
    private final QueryShoppingCartService service;
    private final QueryShoppingCartController controller;

    public QueryShoppingCartControllerTest() {
        this.service = Mockito.mock(QueryShoppingCartService.class);
        this.controller = new QueryShoppingCartController(service);
    }

    @BeforeEach
    public void setUp() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .addPlaceholderValue("client.url", "http://localhost:4200")
                .build();
    }

    @Test
    public void findById() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .get(RESOURCE_API + "/1")
                .content(mapper.writeValueAsString(ShoppingCartDTO.builder().build()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);
        mockMvc
                .perform(request)
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());

    }

    @Test
    public void findAmountOfItemsInShoppingCartByUserId() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .get(RESOURCE_API + "/items/count/1")
                .content(mapper.writeValueAsString(ShoppingCartDTO.builder().build()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);
        mockMvc
                .perform(request)
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
    }

    @Test
    public void getByUserId() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders
                .get(RESOURCE_API + "/user/1")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON);
        mockMvc
                .perform(request)
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
    }
}
