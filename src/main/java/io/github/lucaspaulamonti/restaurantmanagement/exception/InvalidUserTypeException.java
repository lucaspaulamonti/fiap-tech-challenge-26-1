package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class InvalidUserTypeException extends RuntimeException {
    public InvalidUserTypeException(String userType) {
        super("Invalid user type: " + userType);
    }
}
