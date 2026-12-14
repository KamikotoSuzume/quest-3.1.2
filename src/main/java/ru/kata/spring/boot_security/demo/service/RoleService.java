package ru.kata.spring.boot_security.demo.service;

import ru.kata.spring.boot_security.demo.models.Role;

import java.util.Optional;
import java.util.Set;

public interface RoleService {
    Set<Role> setRoles(String name);
    Optional<Role> findRoleByName(String name);
    void save(String name);
}
