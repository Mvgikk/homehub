package com.homehub.shopping.application.strategy;

import com.homehub.shopping.domain.model.Unit;
import java.math.BigDecimal;

public record ShoppingItemDraft(
        String name,
        BigDecimal quantity,
        Unit unit
) {
}