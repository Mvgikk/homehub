package com.homehub.shopping.application.exception;

public class ShoppingResourceNotFoundException
        extends RuntimeException {

    public ShoppingResourceNotFoundException(String message) {
        super(message);
    }
}