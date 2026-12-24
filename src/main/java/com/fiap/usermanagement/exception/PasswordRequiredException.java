package com.fiap.usermanagement.exception;

public class PasswordRequiredException extends RuntimeException {
    public PasswordRequiredException() {
        super("Password is required");
    }
}
