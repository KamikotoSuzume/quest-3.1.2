package ru.kata.spring.boot_security.demo.dao;


import ru.kata.spring.boot_security.demo.models.Role;
import ru.kata.spring.boot_security.demo.models.User;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface UserDao {

    void addUser(User user);

    void removeUser(long id);

//    void updateUser(long id, String name, int age, String password, Set<Role> roleSet);

    User getUserWithRoleById(long id);

    Optional<User> getUserWithRoleByName(String name);

    List<User> showAllUsers();
}
