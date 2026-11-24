package com.homehub.shopping.application.service;

import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.*;
import com.homehub.shopping.domain.model.Unit;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShoppingInputServiceTest {

    @Test
    void shouldUseLlmStrategyToPrepareShoppingItems() {
        // Given
        ShoppingInputStrategy llmStrategy =
                mock(ShoppingInputStrategy.class);

        ShoppingCommandExecutor executor =
                mock(ShoppingCommandExecutor.class);

        ShoppingInput input =
                new NaturalLanguageShoppingInput(
                        "Kup dwa litry mleka"
                );

        ShoppingItemDraft milk = new ShoppingItemDraft(
                "Mleko",
                BigDecimal.valueOf(2),
                Unit.LITER
        );

        when(llmStrategy.supports(input))
                .thenReturn(true);

        when(llmStrategy.prepare(input))
                .thenReturn(List.of(milk));

        ShoppingInputService service =
                new ShoppingInputService(
                        List.of(llmStrategy),
                        executor
                );

        // When
        List<ShoppingItemDraft> result =
                service.prepare(input);

        // Then
        assertEquals(List.of(milk), result);

        verify(llmStrategy).supports(input);
        verify(llmStrategy).prepare(input);

        verifyNoInteractions(executor);
    }
}