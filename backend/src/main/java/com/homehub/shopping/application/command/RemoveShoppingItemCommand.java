package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.model.ShoppingList;

public class RemoveShoppingItemCommand
        extends AbstractExistingShoppingListCommand {

    private final Long itemId;

    public RemoveShoppingItemCommand(
            Long listId,
            Long itemId) {

        super(listId);
        this.itemId = itemId;
    }

    @Override
    protected void executeOnList(ShoppingList shoppingList) {
        shoppingList.removeItem(itemId);
    }
}