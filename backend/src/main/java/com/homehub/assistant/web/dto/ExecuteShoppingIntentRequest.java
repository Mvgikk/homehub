package com.homehub.assistant.web.dto;

import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ExecuteShoppingIntentRequest(
        @NotNull ShoppingIntentType intent,
        @Size(max = 50) List<ShoppingItemDraft> items,
        Long targetItemId
) {
}