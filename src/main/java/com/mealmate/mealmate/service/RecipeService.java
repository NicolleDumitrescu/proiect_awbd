package com.mealmate.mealmate.service;

import com.mealmate.mealmate.entity.Recipe;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RecipeService {

    Recipe create(Recipe recipe);

    List<Recipe> getAll();

    Recipe getById(Long id);

    Recipe update(Long id, Recipe recipe);

    void delete(Long id);

    Page<Recipe> getAllPaged(int page, int size, String sortBy, String sortDir);
}