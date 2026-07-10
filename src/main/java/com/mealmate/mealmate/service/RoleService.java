package com.mealmate.mealmate.service;

import com.mealmate.mealmate.entity.Role;

import java.util.List;

public interface RoleService {

    Role create(Role role);

    List<Role> getAll();

    Role getById(Long id);

    Role update(Long id, Role role);

    void delete(Long id);
}