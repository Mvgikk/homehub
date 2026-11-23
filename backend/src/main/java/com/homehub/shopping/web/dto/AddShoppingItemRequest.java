package com.homehub.shopping.web.dto;

import com.homehub.shopping.domain.model.Unit;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record AddShoppingItemRequest(
        @NotBlank String name,
        @NotNull @DecimalMin("0.001") BigDecimal quantity,
        @NotNull Unit unit
) {}