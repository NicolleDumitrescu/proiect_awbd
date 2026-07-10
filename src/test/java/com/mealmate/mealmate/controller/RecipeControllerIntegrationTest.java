package com.mealmate.mealmate.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mealmate.mealmate.entity.Category;
import com.mealmate.mealmate.entity.Recipe;
import com.mealmate.mealmate.repository.CategoryRepository;
import com.mealmate.mealmate.repository.RecipeRepository;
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
class RecipeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Category category;

    @BeforeEach
    void setUp() {
        recipeRepository.deleteAll();
        categoryRepository.deleteAll();

        category = new Category();
        category.setName("Dinner");
        category = categoryRepository.save(category);
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldCreateRecipe() throws Exception {
        Recipe recipe = new Recipe();
        recipe.setTitle("Chicken Soup");
        recipe.setDescription("Simple soup recipe");
        recipe.setCookingTime(45);
        recipe.setDifficulty("EASY");
        recipe.setInstructions("Boil chicken and vegetables.");
        recipe.setCategory(category);

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recipe)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Chicken Soup"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnAllRecipes() throws Exception {
        Recipe recipe = new Recipe();
        recipe.setTitle("Pasta");
        recipe.setDescription("Simple pasta");
        recipe.setCookingTime(20);
        recipe.setDifficulty("EASY");
        recipe.setInstructions("Boil pasta and add sauce.");
        recipe.setCategory(category);

        recipeRepository.save(recipe);

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteRecipeAsAdmin() throws Exception {
        Recipe recipe = new Recipe();
        recipe.setTitle("Salad");
        recipe.setDescription("Fresh salad");
        recipe.setCookingTime(10);
        recipe.setDifficulty("EASY");
        recipe.setInstructions("Mix vegetables.");
        recipe.setCategory(category);

        recipe = recipeRepository.save(recipe);

        mockMvc.perform(delete("/api/recipes/" + recipe.getId()))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnForbiddenWhenUserDeletesRecipe() throws Exception {
        Recipe recipe = new Recipe();
        recipe.setTitle("Burger");
        recipe.setDescription("Homemade burger");
        recipe.setCookingTime(30);
        recipe.setDifficulty("MEDIUM");
        recipe.setInstructions("Cook patty and assemble burger.");
        recipe.setCategory(category);

        recipe = recipeRepository.save(recipe);

        mockMvc.perform(delete("/api/recipes/" + recipe.getId()))
                .andExpect(status().isForbidden());
    }
}