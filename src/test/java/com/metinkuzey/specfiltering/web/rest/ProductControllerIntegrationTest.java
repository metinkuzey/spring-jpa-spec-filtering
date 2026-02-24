package com.metinkuzey.specfiltering.web.rest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldFilterProductsByCategoryAndPagination() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .param("category", "accessory")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sortBy", "price")
                        .param("sortDir", "asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.size").value(2));
    }

    @Test
    void shouldReturnBadRequestForInvalidSortBy() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .param("sortBy", "hack"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("unsupported sortBy: hack"));
    }
}
