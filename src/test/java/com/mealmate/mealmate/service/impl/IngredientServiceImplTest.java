package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Ingredient;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.IngredientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IngredientServiceImplTest {

    @Mock
    private IngredientRepository ingredientRepository;

    @InjectMocks
    private IngredientServiceImpl ingredientService;

    @Test
    void shouldCreateIngredient() {
        Ingredient ingredient = new Ingredient(null, "Eggs");
        Ingredient savedIngredient = new Ingredient(1L, "Eggs");

        when(ingredientRepository.save(ingredient)).thenReturn(savedIngredient);

        Ingredient result = ingredientService.create(ingredient);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Eggs", result.getName());
        verify(ingredientRepository, times(1)).save(ingredient);
    }

    @Test
    void shouldReturnAllIngredients() {
        List<Ingredient> ingredients = List.of(
                new Ingredient(1L, "Eggs"),
                new Ingredient(2L, "Milk")
        );

        when(ingredientRepository.findAll()).thenReturn(ingredients);

        List<Ingredient> result = ingredientService.getAll();

        assertEquals(2, result.size());
        assertEquals("Eggs", result.get(0).getName());
        verify(ingredientRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnIngredientById() {
        Ingredient ingredient = new Ingredient(1L, "Eggs");

        when(ingredientRepository.findById(1L)).thenReturn(Optional.of(ingredient));

        Ingredient result = ingredientService.getById(1L);

        assertNotNull(result);
        assertEquals("Eggs", result.getName());
        verify(ingredientRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenIngredientNotFound() {
        when(ingredientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> ingredientService.getById(1L));

        verify(ingredientRepository, times(1)).findById(1L);
    }

    @Test
    void shouldUpdateIngredient() {
        Ingredient existingIngredient = new Ingredient(1L, "Eggs");
        Ingredient updatedIngredient = new Ingredient(null, "Cheese");
        Ingredient savedIngredient = new Ingredient(1L, "Cheese");

        when(ingredientRepository.findById(1L)).thenReturn(Optional.of(existingIngredient));
        when(ingredientRepository.save(existingIngredient)).thenReturn(savedIngredient);

        Ingredient result = ingredientService.update(1L, updatedIngredient);

        assertNotNull(result);
        assertEquals("Cheese", result.getName());
        verify(ingredientRepository, times(1)).findById(1L);
        verify(ingredientRepository, times(1)).save(existingIngredient);
    }

    @Test
    void shouldDeleteIngredient() {
        doNothing().when(ingredientRepository).deleteById(1L);

        ingredientService.delete(1L);

        verify(ingredientRepository, times(1)).deleteById(1L);
    }
}