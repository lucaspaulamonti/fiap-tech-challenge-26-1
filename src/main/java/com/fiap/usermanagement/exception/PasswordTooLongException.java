package com.fiap.usermanagement.exception;

public class PasswordTooLongException extends RuntimeException {
    public PasswordTooLongException(int maxBytes) {
        super("Password must be at most " + maxBytes + " bytes");
    }
}
