package ru.kata.spring.boot_security.demo.service;

public class UserOperationResult {
    private final boolean success;
    private final String errorMessage;

    public UserOperationResult(boolean success, String errorMessage) {
        this.success = success;
        this.errorMessage = errorMessage;
    }


    public boolean isSuccess() {
        return success;
    }

    public String getErrorMassage() {
        return errorMessage;
    }
}
