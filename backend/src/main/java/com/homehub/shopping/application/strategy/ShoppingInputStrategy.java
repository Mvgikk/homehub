package com.homehub.shopping.application.strategy;

import java.util.List;

public interface ShoppingInputStrategy {

    boolean supports(ShoppingInput input);

    List<ShoppingItemDraft> prepare(ShoppingInput input);
}