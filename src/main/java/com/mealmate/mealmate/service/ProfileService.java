package com.mealmate.mealmate.service;

import com.mealmate.mealmate.dto.ProfileDto;

import java.util.List;

public interface ProfileService {

    ProfileDto create(ProfileDto profileDto);

    List<ProfileDto> getAll();

    ProfileDto getById(Long id);

    ProfileDto update(Long id, ProfileDto profileDto);

    void delete(Long id);
}