package com.homehub.shopping.application.command;

import com.homehub.shopping.application.exception.ShoppingResourceNotFoundException;
import com.homehub.shopping.domain.model.*;
import com.homehub.shopping.domain.repository.ShoppingListRepository;

import java.math.BigDecimal;

public record AddShoppingItemCommand(
        Long listId,
        String name,
        BigDecimal quantity,
        Unit unit
) implements IShoppingCommand {

    @Override
    public void execute(ShoppingListRepository repository) {

        ShoppingList list = repository.findById(listId)
                .orElseThrow(() ->
                        new ShoppingResourceNotFoundException(
                                "Shopping list not found: " + listId
                        )
                );

        ShoppingItem item = new ShoppingItem(
                name,
                quantity,
                unit
        );

        list.addItem(item);
    }
}