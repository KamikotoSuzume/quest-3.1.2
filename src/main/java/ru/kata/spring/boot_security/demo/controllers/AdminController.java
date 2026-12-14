package ru.kata.spring.boot_security.demo.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.kata.spring.boot_security.demo.dto.UserCreateByAdminDto;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.service.UserOperationResult;
import ru.kata.spring.boot_security.demo.service.UserService;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    @Autowired
    public AdminController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping(value = "/users")
    public String getUsers(Model model) {
        List<User> userList = userService.showAllUsers();
        model.addAttribute("users", userList);
        return "users";
    }

    @GetMapping("/users/new")
    public String createUser(Model model) {
        model.addAttribute("userCreateByAdminDto", new UserCreateByAdminDto());
        return "add-user";
    }

    @PostMapping(value = "/users-add")
    public String addUser(@Valid @ModelAttribute UserCreateByAdminDto userDto,
                          BindingResult bindingResult,
                          Model model) {

        if (bindingResult.hasErrors()) {
            return "add-user";
        }

        UserOperationResult result = userService.addUser(
                userDto.getName(),
                userDto.getAge(),
                userDto.getPassword(),
                userDto.getRole());

        if (!result.isSuccess()) {
            model.addAttribute("error", result.getErrorMassage());
            return "add-user";
        } else {
            return "redirect:/admin/users";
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
                             @RequestParam("role") String role,
                             Model model) {
        UserOperationResult result = userService.updateUser(id, name, age, password, role);
        if (result.isSuccess()) {
            return "redirect:/admin/users";
        } else {
            model.addAttribute("error", result.getErrorMassage());
            User user = userService.getUser(id);
            model.addAttribute("user", user);
            return "update-user";
        }
    }

    @GetMapping("/user")
    public String getUser(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("user", user);
        return "user";
    }
}
