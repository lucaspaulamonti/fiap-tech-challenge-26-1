package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class PasswordRequiredException extends RuntimeException {
    public PasswordRequiredException() {
        super("Password is required");
    }
}
