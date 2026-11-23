package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.model.ShoppingList;

public class MarkItemAsPurchasedCommand
        extends AbstractExistingShoppingListCommand {

    private final Long itemId;

    public MarkItemAsPurchasedCommand(
            Long listId,
            Long itemId) {

        super(listId);
        this.itemId = itemId;
    }

    @Override
    protected void executeOnList(ShoppingList shoppingList) {
        shoppingList.markItemAsPurchased(itemId);
    }
}