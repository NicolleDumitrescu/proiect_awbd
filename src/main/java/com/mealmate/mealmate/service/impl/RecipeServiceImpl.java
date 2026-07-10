package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Recipe;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.RecipeRepository;
import com.mealmate.mealmate.service.RecipeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;

    @Override
    public Recipe create(Recipe recipe) {
        log.info("Creating recipe with title: {}", recipe.getTitle());

        Recipe savedRecipe = recipeRepository.save(recipe);

        log.info("Recipe created successfully with id: {}", savedRecipe.getId());
        return savedRecipe;
    }

    @Override
    public List<Recipe> getAll() {
        log.debug("Fetching all recipes");
        return recipeRepository.findAll();
    }

    @Override
    public Recipe getById(Long id) {
        log.debug("Fetching recipe with id: {}", id);

        return recipeRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Recipe not found with id: {}", id);
                    return new ResourceNotFoundException("Recipe not found");
                });
    }

    @Override
    public Recipe update(Long id, Recipe recipe) {
        log.info("Updating recipe with id: {}", id);

        Recipe existing = getById(id);

        existing.setTitle(recipe.getTitle());
        existing.setDescription(recipe.getDescription());
        existing.setCookingTime(recipe.getCookingTime());
        existing.setDifficulty(recipe.getDifficulty());
        existing.setInstructions(recipe.getInstructions());
        existing.setCategory(recipe.getCategory());
        existing.setIngredients(recipe.getIngredients());

        Recipe updatedRecipe = recipeRepository.save(existing);

        log.info("Recipe updated successfully with id: {}", updatedRecipe.getId());
        return updatedRecipe;
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting recipe with id: {}", id);

        Recipe existing = getById(id);
        recipeRepository.delete(existing);

        log.info("Recipe deleted successfully with id: {}", id);
    }

    @Override
    public Page<Recipe> getAllPaged(int page, int size, String sortBy, String sortDir) {
        log.debug("Fetching paged recipes: page={}, size={}, sortBy={}, sortDir={}",
                page, size, sortBy, sortDir);

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return recipeRepository.findAll(pageable);
    }
}