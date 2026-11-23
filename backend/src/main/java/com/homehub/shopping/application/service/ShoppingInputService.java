package com.homehub.shopping.application.service;

import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.*;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingInputService {

    private final List<ShoppingInputStrategy> shoppingInputStrategies;
    private final ShoppingCommandExecutor shoppingCommandExecutor;

    public ShoppingInputService(
            List<ShoppingInputStrategy> shoppingInputStrategies,
            ShoppingCommandExecutor shoppingCommandExecutor) {

        this.shoppingInputStrategies = List.copyOf(shoppingInputStrategies);
        this.shoppingCommandExecutor = shoppingCommandExecutor;
    }

    public List<ShoppingItemDraft> prepare(ShoppingInput input) {

        ShoppingInputStrategy strategy = shoppingInputStrategies.stream()
                .filter(s -> s.supports(input))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No strategy supports this input"
                        )
                );

        return strategy.prepare(input);
    }

    public void addItems(Long listId, ShoppingInput input) {

        List<ShoppingItemDraft> items = prepare(input);

        List<ShoppingCommand> commands = items.stream()
                .map(item -> (ShoppingCommand)
                        new AddShoppingItemCommand(
                                listId,
                                item.name(),
                                item.quantity(),
                                item.unit()
                        )
                )
                .toList();

        shoppingCommandExecutor.executeAll(commands);
    }
}