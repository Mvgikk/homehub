package com.homehub.shopping.application.strategy;

import java.util.List;

public record ManualShoppingInput(
        List<ShoppingItemDraft> items
) implements ShoppingInput {
}