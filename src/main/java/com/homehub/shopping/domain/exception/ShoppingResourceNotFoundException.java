package com.homehub.shopping.domain.exception;

public class ShoppingResourceNotFoundException
        extends RuntimeException {

    public ShoppingResourceNotFoundException(String message) {
        super(message);
    }
}