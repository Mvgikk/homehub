package com.homehub.assistant.application.dto;

import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;
import com.homehub.shopping.web.dto.ShoppingItemResponse;

import java.util.List;

public record ResolvedShoppingIntent(
        ShoppingIntentType intent,
        List<ShoppingItemDraft> items,
        Long targetItemId,
        List<ShoppingItemResponse> pendingItems,
        String message,
        boolean requiresConfirmation
) {
}