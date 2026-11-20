package com.homehub.assistant.application.dto;

import java.util.List;

public record ParsedShoppingItems(
        List<ParsedShoppingItem> items
) {
}