package com.homehub.shopping.application.strategy;

public sealed interface ShoppingInput
        permits ManualShoppingInput,
        TemplateShoppingInput,
        NaturalLanguageShoppingInput {
}