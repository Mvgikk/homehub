package com.homehub.assistant.application.dto;

import java.math.BigDecimal;

public record ParsedShoppingItem(
        String name,
        BigDecimal quantity,
        String unit
) {
}