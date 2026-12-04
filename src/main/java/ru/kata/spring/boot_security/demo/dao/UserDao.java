package ru.kata.spring.boot_security.demo.dao;



import ru.kata.spring.boot_security.demo.models.User;

import java.util.List;
import java.util.Optional;

public interface UserDao {

    void addUser(User user);

    void removeUser(long id);

    void updateUser(long id, String name, int age);

    User getUser(long id);

    Optional<User> getUserByName(String name);

    List<User> showAllUsers();
}
