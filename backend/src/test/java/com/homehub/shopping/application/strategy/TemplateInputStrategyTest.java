package com.homehub.shopping.application.strategy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TemplateInputStrategyTest {

    private final TemplateInputStrategy strategy =
            new TemplateInputStrategy();

    @Test
    void shouldSupportTemplateInput() {
        // Given
        ShoppingInput input = new TemplateShoppingInput(
                ShoppingTemplate.SPAGHETTI
        );

        // When
        boolean supported = strategy.supports(input);

        // Then
        assertTrue(supported);
    }

    @Test
    void shouldNotSupportManualInput() {
        // Given
        ShoppingInput input = new ManualShoppingInput(
                List.of()
        );

        // When
        boolean supported = strategy.supports(input);

        // Then
        assertFalse(supported);
    }

    @Test
    void shouldPrepareSpaghettiIngredients() {
        // Given
        ShoppingInput input = new TemplateShoppingInput(
                ShoppingTemplate.SPAGHETTI
        );

        // When
        List<ShoppingItemDraft> items =
                strategy.prepare(input);

        // Then
        assertEquals(5, items.size());

        assertTrue(items.stream()
                .anyMatch(item ->
                        item.name().equals("Makaron")
                ));

        assertTrue(items.stream()
                .anyMatch(item ->
                        item.name().equals("Mięso mielone")
                ));
    }
}