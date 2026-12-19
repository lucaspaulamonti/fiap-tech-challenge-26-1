package com.fiap.user_management.application.exceptions;

public class InvalidUserTypeException extends RuntimeException {
    public InvalidUserTypeException(String userType) {
        super("Invalid user type: " + userType);
    }
}
