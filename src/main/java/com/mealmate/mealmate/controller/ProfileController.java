package com.mealmate.mealmate.controller;

import com.mealmate.mealmate.dto.ProfileDto;
import com.mealmate.mealmate.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping
    public ProfileDto create(@Valid @RequestBody ProfileDto profileDto) {
        return profileService.create(profileDto);
    }

    @GetMapping
    public List<ProfileDto> getAll() {
        return profileService.getAll();
    }

    @GetMapping("/{id}")
    public ProfileDto getById(@PathVariable Long id) {
        return profileService.getById(id);
    }

    @PutMapping("/{id}")
    public ProfileDto update(@PathVariable Long id, @Valid @RequestBody ProfileDto profileDto) {
        return profileService.update(id, profileDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        profileService.delete(id);
    }
}