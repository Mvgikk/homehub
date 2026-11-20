package com.homehub.shopping.application.strategy;

public record NaturalLanguageShoppingInput(
        String message
) implements ShoppingInput {
}