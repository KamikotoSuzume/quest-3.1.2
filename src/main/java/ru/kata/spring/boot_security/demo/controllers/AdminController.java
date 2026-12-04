package ru.kata.spring.boot_security.demo.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    @Autowired
    public AdminController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping(value = "/users", produces = "text/plain;charset=UTF-8")
    public String getUsers(Model model) {
        List<User> userList = userService.showAllUsers();
        model.addAttribute("users", userList);
        return "users";
    }

    @GetMapping("/users/new")
    public String createUser() {
        return "add-user";
    }

    @PostMapping(value = "/users-add", produces = "text/plain;charset=UTF-8")
    public String addUser(@RequestParam("name") String name,
                          @RequestParam("age") int age) {

        User user = new User(name, age);
        userService.addUser(user);

        return "redirect:/admin/users";
    }

    @PostMapping(value = "/users/delete", produces = "text/plain;charset=UTF-8")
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

    @PostMapping(value = "/users-update", produces = "text/plain;charset=UTF-8")
    public String updateUser(@RequestParam("id") long id,
                             @RequestParam("name") String name,
                             @RequestParam("age") int age) {
        userService.updateUser(id, name, age);
        return "redirect:/admin/users";
    }

    @GetMapping("/user")
    public String getUser(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("user", user);
        return "user";
    }
}
