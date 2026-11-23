package com.homehub.assistant.application.dto;

import java.util.List;

public record ParsedShoppingIntent(
        String intent,
        List<ParsedShoppingItem> items,
        String targetItemName,
        String clarificationQuestion
) {
}