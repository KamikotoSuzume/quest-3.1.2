package ru.kata.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.kata.spring.boot_security.demo.dto.UserRegistrationDto;
import ru.kata.spring.boot_security.demo.service.UserOperationResult;
import ru.kata.spring.boot_security.demo.service.UserService;

import javax.validation.Valid;


@Controller
public class RegistController {

    private UserService userService;

    @Autowired
    public RegistController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/registration")
    public String regist(Model model) {
        model.addAttribute("userRegistrationDto", new UserRegistrationDto());
        return "registration";
    }

    @PostMapping(value = "/registration")
    public String registNewUser(@Valid @ModelAttribute UserRegistrationDto registrationDto,
                                BindingResult bindingResult,
                                Model model) {

       if(bindingResult.hasErrors()) {
           return "registration";
       }

        UserOperationResult result = userService.registUser(
                registrationDto.getName(),
                registrationDto.getAge(),
                registrationDto.getPassword());

        if (!result.isSuccess()) {
            model.addAttribute("error", result.getErrorMassage());
            return "registration";
        } else {
            return "redirect:/login";
        }
    }
}
