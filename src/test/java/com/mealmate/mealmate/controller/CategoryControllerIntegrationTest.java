package com.mealmate.mealmate.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mealmate.mealmate.entity.Category;
import com.mealmate.mealmate.repository.CategoryRepository;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CategoryRepository categoryRepository;

    @BeforeEach
    void setUp() {
        categoryRepository.deleteAll();
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldCreateCategory() throws Exception {
        Category category = new Category();
        category.setName("Breakfast");
        category.setDescription("Morning recipes");

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(category)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Breakfast"))
                .andExpect(jsonPath("$.description").value("Morning recipes"));
    }

    @Test
    void shouldReturnAllCategories() throws Exception {
        Category category1 = new Category();
        category1.setName("Breakfast");
        category1.setDescription("Morning recipes");

        Category category2 = new Category();
        category2.setName("Lunch");
        category2.setDescription("Afternoon recipes");

        categoryRepository.save(category1);
        categoryRepository.save(category2);

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteCategoryAsAdmin() throws Exception {
        Category category = new Category();
        category.setName("Dinner");
        category.setDescription("Evening recipes");
        Category saved = categoryRepository.save(category);

        mockMvc.perform(delete("/api/categories/" + saved.getId()))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnForbiddenWhenUserDeletesCategory() throws Exception {
        Category category = new Category();
        category.setName("Snack");
        category.setDescription("Quick recipes");
        Category saved = categoryRepository.save(category);

        mockMvc.perform(delete("/api/categories/" + saved.getId()))
                .andExpect(status().isForbidden());
    }
}