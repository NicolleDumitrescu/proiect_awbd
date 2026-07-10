package com.mealmate.mealmate.service.impl;

import com.mealmate.mealmate.entity.Role;
import com.mealmate.mealmate.exception.ResourceNotFoundException;
import com.mealmate.mealmate.repository.RoleRepository;
import com.mealmate.mealmate.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public Role create(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role getById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
    }

    @Override
    public Role update(Long id, Role role) {
        Role existing = getById(id);
        existing.setName(role.getName());
        return roleRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Role existing = getById(id);
        roleRepository.delete(existing);
    }
}