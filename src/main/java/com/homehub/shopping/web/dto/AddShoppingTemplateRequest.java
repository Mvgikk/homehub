package com.homehub.shopping.web.dto;

import com.homehub.shopping.application.strategy.ShoppingTemplate;
import jakarta.validation.constraints.NotNull;

public record AddShoppingTemplateRequest(
        @NotNull ShoppingTemplate template
) {
}