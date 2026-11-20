package com.homehub.shopping.application.service;

import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.*;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingInputService {

    private final List<ShoppingInputStrategy> strategies;
    private final ShoppingCommandExecutor commandExecutor;

    public ShoppingInputService(
            List<ShoppingInputStrategy> strategies,
            ShoppingCommandExecutor commandExecutor) {

        this.strategies = List.copyOf(strategies);
        this.commandExecutor = commandExecutor;
    }

    public List<ShoppingItemDraft> prepare(ShoppingInput input) {

        ShoppingInputStrategy strategy = strategies.stream()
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

        List<IShoppingCommand> commands = items.stream()
                .map(item -> (IShoppingCommand)
                        new AddShoppingItemCommand(
                                listId,
                                item.name(),
                                item.quantity(),
                                item.unit()
                        )
                )
                .toList();

        commandExecutor.executeAll(commands);
    }
}