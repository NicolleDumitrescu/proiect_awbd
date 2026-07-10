package com.mealmate.mealmate.repository;

import com.mealmate.mealmate.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}