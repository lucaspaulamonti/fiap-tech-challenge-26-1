package com.fiap.user_management.application.exceptions;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String username) {
        super("Username already registered: " + username);
    }
}
