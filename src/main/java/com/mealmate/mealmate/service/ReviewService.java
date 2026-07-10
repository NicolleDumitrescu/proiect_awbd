package com.mealmate.mealmate.service;


import com.mealmate.mealmate.entity.Review;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ReviewService {

    Review create(Review review);

    List<Review> getAll();

    Review getById(Long id);

    Review update(Long id, Review review);

    void delete(Long id);

    Page<Review> getAllPaged(int page, int size, String sortBy, String sortDir);
}