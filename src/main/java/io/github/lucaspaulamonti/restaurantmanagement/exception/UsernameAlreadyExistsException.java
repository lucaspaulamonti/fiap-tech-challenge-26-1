package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String username) {
        super("Username already registered: " + username);
    }
}
