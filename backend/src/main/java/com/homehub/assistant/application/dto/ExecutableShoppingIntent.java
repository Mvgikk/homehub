package com.homehub.assistant.application.dto;

import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;

import java.util.List;

public record ExecutableShoppingIntent(
        ShoppingIntentType intent,
        List<ShoppingItemDraft> items,
        Long targetItemId
) {
}