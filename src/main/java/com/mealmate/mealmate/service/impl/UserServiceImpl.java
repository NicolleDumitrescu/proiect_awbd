package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Role;
import com.mealmate.mealmate.entity.User;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.RoleRepository;
import com.mealmate.mealmate.repository.UserRepository;
import com.mealmate.mealmate.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User create(User user) {
        log.info("Creating new user with username: {}", user.getUsername());

        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> {
                    log.error("Default role USER not found");
                    return new ResourceNotFoundException("Default role USER not found");
                });

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(roles);

        User savedUser = userRepository.save(user);
        log.info("User created successfully with id: {}", savedUser.getId());

        return savedUser;
    }

    @Override
    public List<User> getAll() {
        log.debug("Fetching all users");
        return userRepository.findAll();
    }

    @Override
    public User getById(Long id) {
        log.debug("Fetching user with id: {}", id);

        return userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", id);
                    return new ResourceNotFoundException("User not found");
                });
    }

    @Override
    public User update(Long id, User user) {
        log.info("Updating user with id: {}", id);

        User existing = getById(id);

        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());

        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(user.getPassword()));
            log.debug("Password updated for user id: {}", id);
        }

        if (user.getRoles() != null && !user.getRoles().isEmpty()) {
            existing.setRoles(user.getRoles());
            log.debug("Roles updated for user id: {}", id);
        }

        User updatedUser = userRepository.save(existing);
        log.info("User updated successfully with id: {}", updatedUser.getId());

        return updatedUser;
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting user with id: {}", id);

        User existing = getById(id);
        userRepository.delete(existing);

        log.info("User deleted successfully with id: {}", id);
    }
}