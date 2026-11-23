package com.homehub.shopping.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InterpretShoppingTextRequest(
        @NotBlank
        @Size(max = 2000)
        String message
) {
}