package com.homehub.shopping.web.dto;

import com.homehub.shopping.domain.model.ShoppingList;
import java.util.List;

public record ShoppingListResponse(
        Long id,
        String name,
        List<ShoppingItemResponse> items
) {
    public static ShoppingListResponse from(
            ShoppingList list) {
        return new ShoppingListResponse(
                list.getId(),
                list.getName(),
                list.getItems().stream()
                        .map(ShoppingItemResponse::from)
                        .toList()
        );
    }
}