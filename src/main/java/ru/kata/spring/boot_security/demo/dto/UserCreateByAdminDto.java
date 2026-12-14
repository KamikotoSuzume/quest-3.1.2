package ru.kata.spring.boot_security.demo.dto;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class UserCreateByAdminDto {

    @NotBlank(message = "Имя не может быть пустым")
    private String name;
    @Min(value = 18, message = "Пользователь не должен быть младше 18 лет")
    @Max(value = 110, message = "Пользователь должен иметь реалистичный возраст")
    private int age;
    @NotBlank(message = "Пароль не должен быть пустым")
    private String password;
    @NotBlank(message = "Необходимо выбрать роль")
    private String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
