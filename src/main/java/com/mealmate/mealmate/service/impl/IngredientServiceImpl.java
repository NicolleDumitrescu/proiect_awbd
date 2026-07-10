package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Ingredient;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.IngredientRepository;
import com.mealmate.mealmate.service.IngredientService;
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
public class IngredientServiceImpl implements IngredientService {

    private final IngredientRepository ingredientRepository;

    @Override
    public Ingredient create(Ingredient ingredient) {
        log.info("Creating ingredient with name: {}", ingredient.getName());
        return ingredientRepository.save(ingredient);
    }

    @Override
    public List<Ingredient> getAll() {
        log.debug("Fetching all ingredients");
        return ingredientRepository.findAll();
    }

    @Override
    public Page<Ingredient> getAllPaged(int page, int size, String sortBy, String sortDir) {
        log.debug("Fetching paged ingredients: page={}, size={}, sortBy={}, sortDir={}",
                page, size, sortBy, sortDir);

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ingredientRepository.findAll(pageable);
    }

    @Override
    public Ingredient getById(Long id) {
        log.debug("Fetching ingredient with id: {}", id);

        return ingredientRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Ingredient not found with id: {}", id);
                    return new ResourceNotFoundException("Ingredient not found");
                });
    }

    @Override
    public Ingredient update(Long id, Ingredient ingredient) {
        log.info("Updating ingredient with id: {}", id);

        Ingredient existing = getById(id);
        existing.setName(ingredient.getName());

        Ingredient updatedIngredient = ingredientRepository.save(existing);

        log.info("Ingredient updated successfully with id: {}", updatedIngredient.getId());
        return updatedIngredient;
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting ingredient with id: {}", id);

        Ingredient existing = getById(id);
        ingredientRepository.delete(existing);

        log.info("Ingredient deleted successfully with id: {}", id);
    }
}