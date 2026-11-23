package com.homehub.shopping.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record AddShoppingItemsRequest(
        @NotEmpty
        List<@Valid AddShoppingItemRequest> items
) {
}