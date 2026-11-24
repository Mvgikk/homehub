package com.homehub.assistant.application.factory;

import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShoppingIntentCommandFactory {

    public List<ShoppingCommand> createCommands(
            Long listId,
            ShoppingIntentType intent,
            List<ShoppingItemDraft> items,
            Long targetItemId) {

        return switch (intent) {

            case ADD_ITEMS ->
                    createAddCommands(listId, items);

            case REMOVE_ITEM ->
                    List.of(
                            new RemoveShoppingItemCommand(
                                    listId,
                                    requireTargetItemId(targetItemId)
                            )
                    );

            case MARK_AS_PURCHASED ->
                    List.of(
                            new MarkItemAsPurchasedCommand(
                                    listId,
                                    requireTargetItemId(targetItemId)
                            )
                    );

            case GET_PENDING_ITEMS, CLARIFICATION ->
                    throw new IllegalArgumentException(
                            "Intent is not executable: " + intent
                    );
        };
    }

    private List<ShoppingCommand> createAddCommands(
            Long listId,
            List<ShoppingItemDraft> items) {

        if (items == null || items.isEmpty() || items.size() > 50) {
            throw new IllegalArgumentException(
                    "Between 1 and 50 shopping items are required"
            );
        }

        return items.stream()
                .<ShoppingCommand>map(item -> {

                    validateItem(item);

                    return new AddShoppingItemCommand(
                            listId,
                            item.name().trim(),
                            item.quantity(),
                            item.unit()
                    );
                })
                .toList();
    }

    private void validateItem(ShoppingItemDraft item) {

        if (item == null ||
                item.name() == null ||
                item.name().isBlank() ||
                item.quantity() == null ||
                item.quantity().signum() <= 0 ||
                item.unit() == null) {

            throw new IllegalArgumentException(
                    "Invalid shopping item"
            );
        }
    }

    private Long requireTargetItemId(Long targetItemId) {

        if (targetItemId == null || targetItemId <= 0) {
            throw new IllegalArgumentException(
                    "Valid target item ID is required"
            );
        }

        return targetItemId;
    }
}