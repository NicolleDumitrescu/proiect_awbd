package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.MealPlan;
import com.mealmate.mealmate.entity.Recipe;
import com.mealmate.mealmate.entity.User;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.MealPlanRepository;
import com.mealmate.mealmate.repository.RecipeRepository;
import com.mealmate.mealmate.repository.UserRepository;
import com.mealmate.mealmate.service.MealPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MealPlanServiceImpl implements MealPlanService {

    private final MealPlanRepository mealPlanRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;

    @Override
    public MealPlan create(MealPlan mealPlan) {
        User user = userRepository.findById(mealPlan.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Set<Recipe> managedRecipes = new HashSet<>();
        for (Recipe recipe : mealPlan.getRecipes()) {
            Recipe managedRecipe = recipeRepository.findById(recipe.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Recipe not found"));
            managedRecipes.add(managedRecipe);
        }

        mealPlan.setUser(user);
        mealPlan.setRecipes(managedRecipes);

        return mealPlanRepository.save(mealPlan);
    }

    @Override
    public List<MealPlan> getAll() {
        return mealPlanRepository.findAll();
    }

    @Override
    public MealPlan getById(Long id) {
        return mealPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meal plan not found"));
    }

    @Override
    public MealPlan update(Long id, MealPlan mealPlan) {
        MealPlan existing = getById(id);

        User user = userRepository.findById(mealPlan.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Set<Recipe> managedRecipes = new HashSet<>();
        for (Recipe recipe : mealPlan.getRecipes()) {
            Recipe managedRecipe = recipeRepository.findById(recipe.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Recipe not found"));
            managedRecipes.add(managedRecipe);
        }

        existing.setTitle(mealPlan.getTitle());
        existing.setStartDate(mealPlan.getStartDate());
        existing.setEndDate(mealPlan.getEndDate());
        existing.setUser(user);
        existing.setRecipes(managedRecipes);

        return mealPlanRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        mealPlanRepository.deleteById(id);
    }
}