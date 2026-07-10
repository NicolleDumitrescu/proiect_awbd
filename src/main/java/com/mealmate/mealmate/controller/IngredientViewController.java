package com.mealmate.mealmate.controller;

import com.mealmate.mealmate.entity.Ingredient;
import com.mealmate.mealmate.service.IngredientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/ingredients")
public class IngredientViewController {

    private final IngredientService ingredientService;

    @GetMapping
    public String listIngredients(Model model) {
        model.addAttribute("ingredients", ingredientService.getAll());
        return "ingredients/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("ingredient", new Ingredient());
        return "ingredients/form";
    }

    @PostMapping
    public String createIngredient(@Valid @ModelAttribute("ingredient") Ingredient ingredient,
                                   BindingResult result) {
        if (result.hasErrors()) {
            return "ingredients/form";
        }

        ingredientService.create(ingredient);
        return "redirect:/ingredients";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("ingredient", ingredientService.getById(id));
        return "ingredients/form";
    }

    @PostMapping("/update/{id}")
    public String updateIngredient(@PathVariable Long id,
                                   @Valid @ModelAttribute("ingredient") Ingredient ingredient,
                                   BindingResult result) {
        if (result.hasErrors()) {
            return "ingredients/form";
        }

        ingredientService.update(id, ingredient);
        return "redirect:/ingredients";
    }

    @PostMapping("/delete/{id}")
    public String deleteIngredient(@PathVariable Long id) {
        ingredientService.delete(id);
        return "redirect:/ingredients";
    }
}
