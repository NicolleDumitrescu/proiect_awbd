package com.mealmate.mealmate.config;

import com.mealmate.mealmate.entity.Role;
import com.mealmate.mealmate.entity.User;
import com.mealmate.mealmate.repository.RoleRepository;
import com.mealmate.mealmate.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role userRole = roleRepository.findByName("USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "USER")));

        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(new Role(null, "ADMIN")));

        if (userRepository.findByUsername("admin").isEmpty()) {
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);

            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@mealmate.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRoles(adminRoles);

            userRepository.save(admin);
        }
    }
}