package ru.kata.spring.boot_security.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.dao.RoleDao;
import ru.kata.spring.boot_security.demo.models.Role;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService {
    private RoleDao roleDao;

    RoleServiceImpl(RoleDao roleDao) {
        this.roleDao = roleDao;
    }

    @Override
    public Set<Role> setRoles(String name) {
        String roleToLower = name.toLowerCase();
        Set<Role> roleSet = new HashSet<>();
        if (roleToLower.equals("admin")) {
            Role adminRole = roleDao.findByName("ROLE_ADMIN")
                    .orElseThrow(() -> new RuntimeException("Role ADMIN is not found"));
            roleSet.add(adminRole);
        } else if (roleToLower.equals("user")) {
            Role userRole = roleDao.findByName("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Role USER is not found"));
            roleSet.add(userRole);
        }
        return roleSet;
    }

    @Override
    public Optional<Role> findRoleByName(String name) {
        return roleDao.findByName(name);
    }

    @Override
    @Transactional
    public void save(String name) {
        if (findRoleByName(name).isEmpty()) {
            Role role = new Role(name);
            roleDao.save(role);
        }
    }
}
