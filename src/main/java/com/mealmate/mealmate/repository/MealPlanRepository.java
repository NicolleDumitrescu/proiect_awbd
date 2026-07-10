package com.mealmate.mealmate.repository;

import com.mealmate.mealmate.entity.MealPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealPlanRepository extends JpaRepository<MealPlan, Long> {
}