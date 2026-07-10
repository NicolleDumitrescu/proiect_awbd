package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Category;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.CategoryRepository;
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
class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    void shouldCreateCategory() {
        Category category = new Category(null, "Breakfast", "Morning recipes");
        Category savedCategory = new Category(1L, "Breakfast", "Morning recipes");

        when(categoryRepository.save(category)).thenReturn(savedCategory);

        Category result = categoryService.create(category);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Breakfast", result.getName());
        verify(categoryRepository, times(1)).save(category);
    }

    @Test
    void shouldReturnAllCategories() {
        List<Category> categories = List.of(
                new Category(1L, "Breakfast", "Morning recipes"),
                new Category(2L, "Lunch", "Afternoon recipes")
        );

        when(categoryRepository.findAll()).thenReturn(categories);

        List<Category> result = categoryService.getAll();

        assertEquals(2, result.size());
        assertEquals("Breakfast", result.get(0).getName());
        verify(categoryRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnCategoryById() {
        Category category = new Category(1L, "Breakfast", "Morning recipes");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        Category result = categoryService.getById(1L);

        assertNotNull(result);
        assertEquals("Breakfast", result.getName());
        verify(categoryRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenCategoryNotFound() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> categoryService.getById(1L));

        verify(categoryRepository, times(1)).findById(1L);
    }

    @Test
    void shouldUpdateCategory() {
        Category existingCategory = new Category(1L, "Breakfast", "Morning recipes");
        Category updatedCategory = new Category(null, "Healthy Breakfast", "Healthy morning recipes");
        Category savedCategory = new Category(1L, "Healthy Breakfast", "Healthy morning recipes");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(existingCategory));
        when(categoryRepository.save(existingCategory)).thenReturn(savedCategory);

        Category result = categoryService.update(1L, updatedCategory);

        assertNotNull(result);
        assertEquals("Healthy Breakfast", result.getName());
        assertEquals("Healthy morning recipes", result.getDescription());
        verify(categoryRepository, times(1)).findById(1L);
        verify(categoryRepository, times(1)).save(existingCategory);
    }

    @Test
    void shouldDeleteCategory() {
        doNothing().when(categoryRepository).deleteById(1L);

        categoryService.delete(1L);

        verify(categoryRepository, times(1)).deleteById(1L);
    }
}