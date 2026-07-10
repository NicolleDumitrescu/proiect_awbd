package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Category;
import com.mealmate.mealmate.entity.Ingredient;
import com.mealmate.mealmate.entity.Recipe;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.RecipeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecipeServiceImplTest {

    @Mock
    private RecipeRepository recipeRepository;

    @InjectMocks
    private RecipeServiceImpl recipeService;

    @Test
    void shouldCreateRecipe() {
        Category category = new Category(1L, "Breakfast", "Morning recipes");
        Ingredient ingredient = new Ingredient(1L, "Eggs");

        Recipe recipe = new Recipe(
                null,
                "Omleta",
                "Omleta simpla",
                10,
                "Easy",
                "Bate ouale si gateste-le in tigaie.",
                category,
                Set.of(ingredient)
        );

        Recipe savedRecipe = new Recipe(
                1L,
                "Omleta",
                "Omleta simpla",
                10,
                "Easy",
                "Bate ouale si gateste-le in tigaie.",
                category,
                Set.of(ingredient)
        );

        when(recipeRepository.save(recipe)).thenReturn(savedRecipe);

        Recipe result = recipeService.create(recipe);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Omleta", result.getTitle());
        verify(recipeRepository, times(1)).save(recipe);
    }

    @Test
    void shouldReturnAllRecipes() {
        Category category = new Category(1L, "Breakfast", "Morning recipes");

        List<Recipe> recipes = List.of(
                new Recipe(1L, "Omleta", "Descriere", 10, "Easy", "Instr", category, Set.of()),
                new Recipe(2L, "Pancakes", "Descriere", 20, "Medium", "Instr", category, Set.of())
        );

        when(recipeRepository.findAll()).thenReturn(recipes);

        List<Recipe> result = recipeService.getAll();

        assertEquals(2, result.size());
        assertEquals("Omleta", result.get(0).getTitle());
        verify(recipeRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnRecipeById() {
        Category category = new Category(1L, "Breakfast", "Morning recipes");
        Recipe recipe = new Recipe(1L, "Omleta", "Descriere", 10, "Easy", "Instr", category, Set.of());

        when(recipeRepository.findById(1L)).thenReturn(Optional.of(recipe));

        Recipe result = recipeService.getById(1L);

        assertNotNull(result);
        assertEquals("Omleta", result.getTitle());
        verify(recipeRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenRecipeNotFound() {
        when(recipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> recipeService.getById(1L));

        verify(recipeRepository, times(1)).findById(1L);
    }

    @Test
    void shouldUpdateRecipe() {
        Category category = new Category(1L, "Breakfast", "Morning recipes");
        Ingredient ingredient = new Ingredient(1L, "Eggs");

        Recipe existingRecipe = new Recipe(
                1L, "Omleta", "Veche", 10, "Easy", "Instr vechi", category, Set.of()
        );

        Recipe updatedRecipe = new Recipe(
                null, "Omleta cu branza", "Noua", 12, "Easy", "Instr noi", category, Set.of(ingredient)
        );

        Recipe savedRecipe = new Recipe(
                1L, "Omleta cu branza", "Noua", 12, "Easy", "Instr noi", category, Set.of(ingredient)
        );

        when(recipeRepository.findById(1L)).thenReturn(Optional.of(existingRecipe));
        when(recipeRepository.save(existingRecipe)).thenReturn(savedRecipe);

        Recipe result = recipeService.update(1L, updatedRecipe);

        assertNotNull(result);
        assertEquals("Omleta cu branza", result.getTitle());
        assertEquals(12, result.getCookingTime());
        verify(recipeRepository, times(1)).findById(1L);
        verify(recipeRepository, times(1)).save(existingRecipe);
    }

    @Test
    void shouldDeleteRecipe() {
        doNothing().when(recipeRepository).deleteById(1L);

        recipeService.delete(1L);

        verify(recipeRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldReturnPagedRecipes() {
        Category category = new Category(1L, "Breakfast", "Morning recipes");

        List<Recipe> recipeList = List.of(
                new Recipe(1L, "Omleta", "Descriere", 10, "Easy", "Instr", category, Set.of()),
                new Recipe(2L, "Pancakes", "Descriere", 20, "Medium", "Instr", category, Set.of())
        );

        Pageable pageable = PageRequest.of(0, 2, Sort.by("title").ascending());
        Page<Recipe> recipePage = new PageImpl<>(recipeList, pageable, recipeList.size());

        when(recipeRepository.findAll(pageable)).thenReturn(recipePage);

        Page<Recipe> result = recipeService.getAllPaged(0, 2, "title", "asc");

        assertNotNull(result);
        assertEquals(2, result.getContent().size());
        assertEquals("Omleta", result.getContent().get(0).getTitle());
        verify(recipeRepository, times(1)).findAll(pageable);
    }
}