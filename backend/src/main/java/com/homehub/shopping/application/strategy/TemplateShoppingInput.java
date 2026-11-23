package com.homehub.shopping.application.strategy;

public record TemplateShoppingInput(
        ShoppingTemplate template
) implements ShoppingInput {
}