package com.mealmate.mealmate.repository;

import com.mealmate.mealmate.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}