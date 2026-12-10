package ru.kata.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;


@Controller
public class RegistController {

    private UserService userService;
    private RoleService roleService;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public RegistController(UserService userService, RoleService roleService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping(value = "/registration")
    public String regist() {
        return "registration";
    }

    @PostMapping(value = "/registration")
    public String registNewUser(@RequestParam("name") String name,
                                @RequestParam("password") String password,
                                @RequestParam("age") int age,
                                @RequestParam("role") String role,
                                Model model) {

        if (userService.findByName(name).isEmpty()) {
            User user = new User(name, age);
            user.setPassword(passwordEncoder.encode(password));
            user.setRoles(roleService.setRoles(role));
            userService.addUser(user);
            return "redirect:/login";
        } else {
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return "registration";
        }
    }
}
