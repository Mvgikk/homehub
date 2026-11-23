package com.homehub.shopping.application.strategy;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ManualInputStrategy implements ShoppingInputStrategy {

    @Override
    public boolean supports(ShoppingInput input) {
        return input instanceof ManualShoppingInput;
    }

    @Override
    public List<ShoppingItemDraft> prepare(ShoppingInput input) {
        if (!(input instanceof ManualShoppingInput manual)) {
            throw new IllegalArgumentException(
                    "Unsupported input for manual strategy"
            );
        }

        if (manual.items() == null || manual.items().isEmpty()) {
            throw new IllegalArgumentException(
                    "Shopping items cannot be empty"
            );
        }

        return manual.items().stream()
                .map(item -> {
                    if (item == null
                            || item.name() == null
                            || item.name().isBlank()
                            || item.quantity() == null
                            || item.quantity().signum() <= 0
                            || item.unit() == null) {
                        throw new IllegalArgumentException(
                                "Invalid shopping item"
                        );
                    }

                    return new ShoppingItemDraft(
                            item.name().trim(),
                            item.quantity(),
                            item.unit()
                    );
                })
                .toList();
    }
}