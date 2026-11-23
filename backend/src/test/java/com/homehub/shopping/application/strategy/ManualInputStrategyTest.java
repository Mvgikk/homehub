package com.homehub.shopping.application.strategy;

import com.homehub.shopping.domain.model.Unit;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ManualInputStrategyTest {

    private final ManualInputStrategy strategy =
            new ManualInputStrategy();

    @Test
    void shouldPrepareManualItems() {
        // Given
        ShoppingItemDraft milk = new ShoppingItemDraft(
                "  Mleko  ",
                BigDecimal.valueOf(2),
                Unit.LITER
        );

        ShoppingInput input = new ManualShoppingInput(
                List.of(milk)
        );

        // When
        List<ShoppingItemDraft> result =
                strategy.prepare(input);

        // Then
        assertEquals(1, result.size());
        assertEquals("Mleko", result.getFirst().name());
        assertEquals(Unit.LITER, result.getFirst().unit());
    }

    @Test
    void shouldRejectEmptyShoppingItems() {
        // Given
        ShoppingInput input = new ManualShoppingInput(
                List.of()
        );

        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> strategy.prepare(input)
        );
    }
}