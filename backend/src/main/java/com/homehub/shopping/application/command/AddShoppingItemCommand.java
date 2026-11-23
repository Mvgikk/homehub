package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.model.ShoppingItem;
import com.homehub.shopping.domain.model.ShoppingList;
import com.homehub.shopping.domain.model.Unit;

import java.math.BigDecimal;

public class AddShoppingItemCommand
        extends AbstractExistingShoppingListCommand {

    private final String name;
    private final BigDecimal quantity;
    private final Unit unit;

    public AddShoppingItemCommand(
            Long listId,
            String name,
            BigDecimal quantity,
            Unit unit) {

        super(listId);

        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    @Override
    protected void executeOnList(ShoppingList shoppingList) {

        ShoppingItem item = new ShoppingItem(
                name,
                quantity,
                unit
        );

        shoppingList.addItem(item);
    }
}