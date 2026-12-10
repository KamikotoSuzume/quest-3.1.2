package ru.kata.spring.boot_security.demo.service;

import ru.kata.spring.boot_security.demo.models.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    void addUser(User user);

    void removeUser(long id);

    void updateUser(long id, String name, int age, String password, String role);

    User getUser(long id);

    List<User> showAllUsers();

    Optional<User> findByName(String name);
}
