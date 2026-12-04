package ru.kata.spring.boot_security.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.dao.UserDao;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.repositories.RoleRepository;

import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    private UserDao userDao;
    private RoleRepository roleRepository;

    @Autowired
    public UserServiceImpl(UserDao userDao, RoleRepository roleRepository) {
        this.userDao = userDao;
        this.roleRepository = roleRepository;
    }


    @Override
    @Transactional
    public void addUser(User user) {
        userDao.addUser(user);

    }

    @Override
    @Transactional
    public void removeUser(long id) {
        userDao.removeUser(id);

    }

    @Override
    @Transactional
    public void updateUser(long id, String name, int age) {
        userDao.updateUser(id, name, age);

    }

    @Override
    @Transactional(readOnly = true)
    public List<User> showAllUsers() {
        return userDao.showAllUsers();
    }

    @Override
    public Optional<User> findByName(String name) {
       return userDao.getUserByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUser(long id) {
        return userDao.getUser(id);
    }
}
