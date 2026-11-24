package com.homehub.assistant.application;

import com.homehub.assistant.application.dto.*;
import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.service.*;
import com.homehub.shopping.domain.model.*;
import com.homehub.shopping.web.dto.*;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShoppingIntentResolverTest {

    private final ShoppingListService listService =
            mock(ShoppingListService.class);

    private final ShoppingInputService inputService =
            mock(ShoppingInputService.class);

    private final ShoppingIntentResolver resolver =
            new ShoppingIntentResolver(listService, inputService);

    @Test
    void shouldResolvePurchaseIntentToExistingItem() {
        // Given
        ShoppingItemResponse milk = new ShoppingItemResponse(
                12L,
                "Mleko",
                BigDecimal.ONE,
                Unit.LITER,
                ShoppingItemStatus.PENDING
        );

        ShoppingListResponse list = new ShoppingListResponse(
                1L,
                "Zakupy",
                List.of(milk)
        );

        when(listService.getList(1L))
                .thenReturn(list);

        ParsedShoppingIntent parsed =
                new ParsedShoppingIntent(
                        "MARK_AS_PURCHASED",
                        List.of(),
                        "mleko",
                        null
                );

        // When
        ResolvedShoppingIntent result =
                resolver.resolve(1L, parsed);

        // Then
        assertEquals(
                ShoppingIntentType.MARK_AS_PURCHASED,
                result.intent()
        );

        assertEquals(12L, result.targetItemId());
        assertTrue(result.requiresConfirmation());
    }

    @Test
    void shouldAskForClarificationWhenItemIsMissing() {
        // Given
        when(listService.getList(1L))
                .thenReturn(new ShoppingListResponse(
                        1L, "Zakupy", List.of()
                ));

        ParsedShoppingIntent parsed =
                new ParsedShoppingIntent(
                        "REMOVE_ITEM",
                        List.of(),
                        "Mleko",
                        null
                );

        // When
        ResolvedShoppingIntent result =
                resolver.resolve(1L, parsed);

        // Then
        assertEquals(
                ShoppingIntentType.CLARIFICATION,
                result.intent()
        );

        assertNull(result.targetItemId());
        assertFalse(result.requiresConfirmation());
    }
}