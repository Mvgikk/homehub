package com.homehub.shopping.application.command;

import com.homehub.shopping.application.exception.ShoppingResourceNotFoundException;
import com.homehub.shopping.domain.model.ShoppingList;
import com.homehub.shopping.domain.repository.ShoppingListRepository;

import java.util.Objects;

public abstract class AbstractExistingShoppingListCommand
        implements ShoppingCommand {

    private final Long listId;

    protected AbstractExistingShoppingListCommand(Long listId) {
        this.listId = Objects.requireNonNull(
                listId,
                "Shopping list ID cannot be null"
        );
    }

    @Override
    public final void execute(ShoppingListRepository repository) {

        ShoppingList shoppingList = repository.findById(listId)
                .orElseThrow(() ->
                        new ShoppingResourceNotFoundException(
                                "Shopping list not found: " + listId
                        )
                );

        executeOnList(shoppingList);
    }

    protected abstract void executeOnList(ShoppingList shoppingList);
}