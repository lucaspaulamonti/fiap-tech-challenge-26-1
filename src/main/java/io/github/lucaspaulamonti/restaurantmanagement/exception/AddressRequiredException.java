package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class AddressRequiredException extends RuntimeException {
    public AddressRequiredException() {
        super("Address is required");
    }
}
