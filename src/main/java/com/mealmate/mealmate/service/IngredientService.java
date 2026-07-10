package com.mealmate.mealmate.service;

import com.mealmate.mealmate.entity.Ingredient;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IngredientService {

    Ingredient create(Ingredient ingredient);

    List<Ingredient> getAll();

    Page<Ingredient> getAllPaged(int page, int size, String sortBy, String sortDir);

    Ingredient getById(Long id);

    Ingredient update(Long id, Ingredient ingredient);

    void delete(Long id);
}