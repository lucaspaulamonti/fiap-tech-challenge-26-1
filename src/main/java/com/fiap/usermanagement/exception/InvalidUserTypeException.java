package com.fiap.usermanagement.exception;

public class InvalidUserTypeException extends RuntimeException {
    public InvalidUserTypeException(String userType) {
        super("Invalid user type: " + userType);
    }
}
