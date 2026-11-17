package com.homehub.shopping.web.dto;

import com.homehub.shopping.domain.model.*;
import java.math.BigDecimal;

public record ShoppingItemResponse(
        Long id,
        String name,
        BigDecimal quantity,
        Unit unit,
        ShoppingItemStatus status
) {
    public static ShoppingItemResponse from(
            ShoppingItem item) {
        return new ShoppingItemResponse(
                item.getId(),
                item.getName(),
                item.getQuantity(),
                item.getUnit(),
                item.getStatus()
        );
    }
}