package com.mealmate.mealmate.service.impl;


import com.mealmate.mealmate.entity.Review;
import com.mealmate.mealmate.exception.ResourceNotFoundException;

import com.mealmate.mealmate.repository.ReviewRepository;
import com.mealmate.mealmate.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;


    @Override
    public Review create(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    @Override
    public Review getById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));
    }

    @Override
    public Review update(Long id, Review review) {
        Review existing = getById(id);
        existing.setRating(review.getRating());
        existing.setComment(review.getComment());
        existing.setUser(review.getUser());
        existing.setRecipe(review.getRecipe());
        return reviewRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        reviewRepository.deleteById(id);
    }

    @Override
    public Page<Review> getAllPaged(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return reviewRepository.findAll(pageable);
    }
}
