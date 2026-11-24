package com.homehub.assistant.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ShoppingAssistantRequest(
        @NotBlank
        @Size(max = 2000)
        String message
) {
}