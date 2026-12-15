package ru.kata.spring.boot_security.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.dao.UserDao;
import ru.kata.spring.boot_security.demo.models.User;

import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    private UserDao userDao;
    private PasswordEncoder passwordEncoder;
    private RoleService roleService;

    @Autowired
    public UserServiceImpl(UserDao userDao, PasswordEncoder passwordEncoder, RoleService roleService) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;
    }


    @Override
    @Transactional
    public UserOperationResult addUser(String name, int age, String password, String role) {
        if (findByName(name).isEmpty()) {
            User user = new User(name, age);
            user.setPassword(passwordEncoder.encode(password));
            user.setRoles(roleService.setRoles(role));
            userDao.addUser(user);
            return new UserOperationResult(true, null);
        } else {
            return new UserOperationResult(false, "Пользователь с этим именем уже существует");
        }
    }

    @Override
    @Transactional
    public UserOperationResult registUser(String name, int age, String password) {
        if (findByName(name).isEmpty()) {
            User user = new User(name, age);
            user.setPassword(passwordEncoder.encode(password));
            user.setRoles(roleService.setRoles("User"));
            userDao.addUser(user);
            return new UserOperationResult(true, null);
        } else {
            return new UserOperationResult(false, "Пользователь с этим именем уже существует");
        }
    }

    @Override
    @Transactional
    public void removeUser(long id) {
        userDao.removeUser(id);

    }

    @Override
    @Transactional
    public UserOperationResult updateUser(long id, String name, int age, String password, String role) {
        //находим редактируемого юзера по id
        User user = userDao.getUserWithRoleById(id);
        //проверяем наличие юзера с указанным именем
        Optional<User> existingUser = findByName(name);
        //если юзер с указанным именем существует и его id не соответствует id редактируемому юзеру,
        // то это другой пользователь, а значит имя занято
        if (existingUser.isPresent() && existingUser.get().getId() != id) {
            return new UserOperationResult(false, "Пользователь с таким именем уже существует");
        }
        if (role == null || (!role.equalsIgnoreCase("admin") && !role.equalsIgnoreCase("user"))) {
            return new UserOperationResult(false, "Роль не указана или выбранная роль не существует");
        }
        user.setName(name);
        user.setAge(age);
        if (password != null && !password.isBlank()) {
            user.setPassword(passwordEncoder.encode(password));
        }
        user.setRoles(roleService.setRoles(role));

        return new UserOperationResult(true, null);

    }

    @Override
    @Transactional(readOnly = true)
    public List<User> showAllUsers() {
        return userDao.showAllUsers();
    }

    @Override
    public Optional<User> findByName(String name) {
        return userDao.getUserWithRoleByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUser(long id) {
        return userDao.getUserWithRoleById(id);
    }
}
