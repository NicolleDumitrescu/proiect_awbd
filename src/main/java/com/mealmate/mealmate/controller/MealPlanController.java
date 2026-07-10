package com.mealmate.mealmate.controller;

import com.mealmate.mealmate.entity.MealPlan;
import com.mealmate.mealmate.service.MealPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/meal-plans")
@RequiredArgsConstructor
public class MealPlanController {

    private final MealPlanService mealPlanService;

    @PostMapping
    public MealPlan create(@Valid @RequestBody MealPlan mealPlan) {
        return mealPlanService.create(mealPlan);
    }

    @GetMapping
    public List<MealPlan> getAll() {
        return mealPlanService.getAll();
    }

    @GetMapping("/{id}")
    public MealPlan getById(@PathVariable Long id) {
        return mealPlanService.getById(id);
    }

    @PutMapping("/{id}")
    public MealPlan update(@PathVariable Long id, @Valid @RequestBody MealPlan mealPlan) {
        return mealPlanService.update(id, mealPlan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        mealPlanService.delete(id);
    }
}