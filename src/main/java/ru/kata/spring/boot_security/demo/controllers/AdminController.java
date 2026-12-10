package ru.kata.spring.boot_security.demo.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private PasswordEncoder passwordEncoder;
    private RoleService roleService;

    @Autowired
    public AdminController(UserService userService, PasswordEncoder passwordEncoder, RoleService roleService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;
    }


    @GetMapping(value = "/users")
    public String getUsers(Model model) {
        List<User> userList = userService.showAllUsers();
        model.addAttribute("users", userList);
        return "users";
    }

    @GetMapping("/users/new")
    public String createUser() {
        return "add-user";
    }

    @PostMapping(value = "/users-add")
    public String addUser(@RequestParam("name") String name,
                          @RequestParam("age") int age,
                          @RequestParam("password") String password,
                          @RequestParam("role") String role, Model model) {

        if (userService.findByName(name).isEmpty()) {
            User user = new User(name, age);
            user.setPassword(passwordEncoder.encode(password));
            user.setRoles(roleService.setRoles(role));
            userService.addUser(user);
            return "redirect:/admin/users";
        } else {
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return "add-user";
        }
    }

    @PostMapping(value = "/users/delete")
    public String deleteUser(@RequestParam("id") long id) {
        userService.removeUser(id);

        return "redirect:/admin/users";
    }

    @GetMapping("/users/update")
    public String changeUser(@RequestParam("id") long id, Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        return "update-user";
    }

    @PostMapping(value = "/users-update")
    public String updateUser(@RequestParam("id") long id,
                             @RequestParam("name") String name,
                             @RequestParam("age") int age,
                             @RequestParam("password") String password,
                             @RequestParam("role") String role) {
        userService.updateUser(id, name, age, password, role);
        return "redirect:/admin/users";
    }

    @GetMapping("/user")
    public String getUser(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("user", user);
        return "user";
    }
}
