package com.mealmate.mealmate.service;

import com.mealmate.mealmate.entity.MealPlan;

import java.util.List;

public interface MealPlanService {

    MealPlan create(MealPlan mealPlan);

    List<MealPlan> getAll();

    MealPlan getById(Long id);

    MealPlan update(Long id, MealPlan mealPlan);

    void delete(Long id);
}