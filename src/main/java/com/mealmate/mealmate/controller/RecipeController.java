package com.mealmate.mealmate.controller;

import com.mealmate.mealmate.entity.Recipe;
import com.mealmate.mealmate.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping
    public Recipe create(@Valid @RequestBody Recipe recipe) {
        return recipeService.create(recipe);
    }

    @GetMapping
    public List<Recipe> getAll() {
        return recipeService.getAll();
    }

    @GetMapping("/{id}")
    public Recipe getById(@PathVariable Long id) {
        return recipeService.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Recipe update(@PathVariable Long id, @Valid @RequestBody Recipe recipe) {
        return recipeService.update(id, recipe);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        recipeService.delete(id);
    }

    @GetMapping("/paged")
    public Page<Recipe> getAllPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return recipeService.getAllPaged(page, size, sortBy, sortDir);
    }
}
