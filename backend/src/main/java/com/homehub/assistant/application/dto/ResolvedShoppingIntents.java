package com.homehub.assistant.application.dto;

import java.util.List;

public record ResolvedShoppingIntents(
        List<ResolvedShoppingIntent> intents
) {
}