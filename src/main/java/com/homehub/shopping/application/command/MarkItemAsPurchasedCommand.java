package com.homehub.shopping.application.command;

import com.homehub.shopping.application.exception.ShoppingResourceNotFoundException;
import com.homehub.shopping.domain.model.ShoppingList;
import com.homehub.shopping.domain.repository.ShoppingListRepository;

public record MarkItemAsPurchasedCommand(
        Long listId,
        Long itemId
) implements IShoppingCommand {

    @Override
    public void execute(ShoppingListRepository repository) {

        ShoppingList list = repository.findById(listId)
                .orElseThrow(() ->
                        new ShoppingResourceNotFoundException(
                                "Shopping list not found: " + listId
                        )
                );

        list.markItemAsPurchased(itemId);
    }
}