package com.mealmate.mealmate.controller;

import com.mealmate.mealmate.entity.Recipe;
import com.mealmate.mealmate.service.CategoryService;
import com.mealmate.mealmate.service.RecipeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recipes")
public class RecipeViewController {

    private final RecipeService recipeService;
    private final CategoryService categoryService;

    @GetMapping
    public String listRecipes(Model model) {
        model.addAttribute("recipes", recipeService.getAll());
        return "recipes/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("recipe", new Recipe());
        model.addAttribute("categories", categoryService.getAll());
        return "recipes/form";
    }

    @PostMapping
    public String createRecipe(@Valid @ModelAttribute("recipe") Recipe recipe,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "recipes/form";
        }

        recipeService.create(recipe);
        return "redirect:/recipes";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("recipe", recipeService.getById(id));
        model.addAttribute("categories", categoryService.getAll());
        return "recipes/form";
    }

    @PostMapping("/update/{id}")
    public String updateRecipe(@PathVariable Long id,
                               @Valid @ModelAttribute("recipe") Recipe recipe,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "recipes/form";
        }

        recipeService.update(id, recipe);
        return "redirect:/recipes";
    }

    @PostMapping("/delete/{id}")
    public String deleteRecipe(@PathVariable Long id) {
        recipeService.delete(id);
        return "redirect:/recipes";
    }
}