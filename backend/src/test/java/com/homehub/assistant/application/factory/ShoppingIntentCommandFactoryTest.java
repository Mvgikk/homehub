package com.homehub.assistant.application.factory;

import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;
import com.homehub.shopping.domain.model.Unit;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingIntentCommandFactoryTest {

    private final ShoppingIntentCommandFactory factory =
            new ShoppingIntentCommandFactory();

    @Test
    void shouldCreateAddCommandsForEachItem() {

        List<ShoppingItemDraft> items = List.of(
                new ShoppingItemDraft(
                        "Milk",
                        BigDecimal.valueOf(2),
                        Unit.LITER
                ),
                new ShoppingItemDraft(
                        "Eggs",
                        BigDecimal.valueOf(6),
                        Unit.PIECE
                )
        );

        List<ShoppingCommand> commands =
                factory.createCommands(
                        1L,
                        ShoppingIntentType.ADD_ITEMS,
                        items,
                        null
                );

        assertEquals(2, commands.size());

        assertInstanceOf(
                AddShoppingItemCommand.class,
                commands.get(0)
        );

        assertInstanceOf(
                AddShoppingItemCommand.class,
                commands.get(1)
        );
    }

    @Test
    void shouldCreateRemoveItemCommand() {

        List<ShoppingCommand> commands =
                factory.createCommands(
                        1L,
                        ShoppingIntentType.REMOVE_ITEM,
                        null,
                        5L
                );

        assertEquals(1, commands.size());

        assertInstanceOf(
                RemoveShoppingItemCommand.class,
                commands.getFirst()
        );
    }

    @Test
    void shouldCreateMarkItemAsPurchasedCommand() {

        List<ShoppingCommand> commands =
                factory.createCommands(
                        1L,
                        ShoppingIntentType.MARK_AS_PURCHASED,
                        null,
                        5L
                );

        assertEquals(1, commands.size());

        assertInstanceOf(
                MarkItemAsPurchasedCommand.class,
                commands.getFirst()
        );
    }

    @Test
    void shouldRejectMissingTargetItemId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> factory.createCommands(
                        1L,
                        ShoppingIntentType.REMOVE_ITEM,
                        null,
                        null
                )
        );
    }

    @Test
    void shouldRejectEmptyItemsList() {

        assertThrows(
                IllegalArgumentException.class,
                () -> factory.createCommands(
                        1L,
                        ShoppingIntentType.ADD_ITEMS,
                        List.of(),
                        null
                )
        );
    }

    @Test
    void shouldRejectNonExecutableIntent() {

        assertThrows(
                IllegalArgumentException.class,
                () -> factory.createCommands(
                        1L,
                        ShoppingIntentType.GET_PENDING_ITEMS,
                        null,
                        null
                )
        );
    }
}