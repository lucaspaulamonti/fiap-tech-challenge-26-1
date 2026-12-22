package com.fiap.user_management.application.exceptions;

public class PasswordTooLongException extends RuntimeException {
    public PasswordTooLongException(int maxBytes) {
        super("Password must be at most " + maxBytes + " bytes");
    }
}
