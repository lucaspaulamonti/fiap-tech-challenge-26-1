package com.fiap.user_management.application.exceptions;

public class PasswordRequiredException extends RuntimeException {
    public PasswordRequiredException() {
        super("Password is required");
    }
}
