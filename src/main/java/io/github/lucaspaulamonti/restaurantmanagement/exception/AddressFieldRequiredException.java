package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class AddressFieldRequiredException extends RuntimeException {
    public AddressFieldRequiredException(String field) {
        super("Address field is required: " + field);
    }
}
