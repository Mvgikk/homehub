package com.homehub.assistant.application.dto;

import java.util.List;

public record ParsedShoppingIntents(
        List<ParsedShoppingIntent> intents
) {
}