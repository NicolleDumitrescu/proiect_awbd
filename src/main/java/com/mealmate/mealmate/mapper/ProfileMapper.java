package com.mealmate.mealmate.mapper;

import com.mealmate.mealmate.dto.ProfileDto;
import com.mealmate.mealmate.entity.Profile;
import com.mealmate.mealmate.entity.User;

public class ProfileMapper {

    public static ProfileDto toDto(Profile profile) {
        ProfileDto dto = new ProfileDto();
        dto.setId(profile.getId());
        dto.setFirstName(profile.getFirstName());
        dto.setLastName(profile.getLastName());
        dto.setAge(profile.getAge());
        dto.setDietaryPreference(profile.getDietaryPreference());

        if (profile.getUser() != null) {
            dto.setUserId(profile.getUser().getId());
        }

        return dto;
    }

    public static Profile toEntity(ProfileDto dto, User user) {
        Profile profile = new Profile();
        profile.setId(dto.getId());
        profile.setFirstName(dto.getFirstName());
        profile.setLastName(dto.getLastName());
        profile.setAge(dto.getAge());
        profile.setDietaryPreference(dto.getDietaryPreference());
        profile.setUser(user);
        return profile;
    }
}