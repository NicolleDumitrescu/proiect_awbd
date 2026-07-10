package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.dto.ProfileDto;
import com.mealmate.mealmate.entity.Profile;
import com.mealmate.mealmate.entity.User;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.mapper.ProfileMapper;
import com.mealmate.mealmate.repository.ProfileRepository;
import com.mealmate.mealmate.repository.UserRepository;
import com.mealmate.mealmate.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    @Override
    public ProfileDto create(ProfileDto profileDto) {
        log.info("Creating profile for user id: {}", profileDto.getUserId());

        User user = userRepository.findById(profileDto.getUserId())
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", profileDto.getUserId());
                    return new ResourceNotFoundException("User not found");
                });

        Profile profile = ProfileMapper.toEntity(profileDto, user);
        Profile savedProfile = profileRepository.save(profile);

        log.info("Profile created successfully with id: {}", savedProfile.getId());
        return ProfileMapper.toDto(savedProfile);
    }

    @Override
    public List<ProfileDto> getAll() {
        log.debug("Fetching all profiles");

        return profileRepository.findAll()
                .stream()
                .map(ProfileMapper::toDto)
                .toList();
    }

    @Override
    public ProfileDto getById(Long id) {
        log.debug("Fetching profile with id: {}", id);

        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Profile not found with id: {}", id);
                    return new ResourceNotFoundException("Profile not found");
                });

        return ProfileMapper.toDto(profile);
    }

    @Override
    public ProfileDto update(Long id, ProfileDto profileDto) {
        log.info("Updating profile with id: {}", id);

        Profile existingProfile = profileRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Profile not found with id: {}", id);
                    return new ResourceNotFoundException("Profile not found");
                });

        User user = userRepository.findById(profileDto.getUserId())
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", profileDto.getUserId());
                    return new ResourceNotFoundException("User not found");
                });

        existingProfile.setFirstName(profileDto.getFirstName());
        existingProfile.setLastName(profileDto.getLastName());
        existingProfile.setAge(profileDto.getAge());
        existingProfile.setDietaryPreference(profileDto.getDietaryPreference());
        existingProfile.setUser(user);

        Profile updatedProfile = profileRepository.save(existingProfile);

        log.info("Profile updated successfully with id: {}", updatedProfile.getId());
        return ProfileMapper.toDto(updatedProfile);
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting profile with id: {}", id);

        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Profile not found with id: {}", id);
                    return new ResourceNotFoundException("Profile not found");
                });

        profileRepository.delete(profile);

        log.info("Profile deleted successfully with id: {}", id);
    }
}