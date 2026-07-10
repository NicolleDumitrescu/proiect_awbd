package com.mealmate.mealmate.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mealmate.mealmate.entity.Ingredient;
import com.mealmate.mealmate.repository.IngredientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class IngredientControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        ingredientRepository.deleteAll();
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldCreateIngredient() throws Exception {

        Ingredient ingredient = new Ingredient();
        ingredient.setName("Tomato");

        mockMvc.perform(post("/api/ingredients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ingredient)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Tomato"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnAllIngredients() throws Exception {

        ingredientRepository.save(new Ingredient(null, "Tomato"));
        ingredientRepository.save(new Ingredient(null, "Chicken"));

        mockMvc.perform(get("/api/ingredients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldDeleteIngredient() throws Exception {

        Ingredient ingredient =
                ingredientRepository.save(new Ingredient(null, "Tomato"));

        mockMvc.perform(delete("/api/ingredients/" + ingredient.getId()))
                .andExpect(status().isOk());
    }
}