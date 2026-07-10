package com.mealmate.mealmate.service;

import com.mealmate.mealmate.entity.Category;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    Category create(Category category);

    List<Category> getAll();

    Category getById(Long id);

    Category update(Long id, Category category);

    void delete(Long id);

    Page<Category> getAllPaged(int page, int size, String sortBy, String sortDir);
}