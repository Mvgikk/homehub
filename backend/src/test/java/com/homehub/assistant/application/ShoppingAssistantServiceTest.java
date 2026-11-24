package com.homehub.assistant.application;

import com.homehub.assistant.application.dto.ExecutableShoppingIntent;
import com.homehub.assistant.application.factory.ShoppingIntentCommandFactory;
import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;
import com.homehub.shopping.domain.model.Unit;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertThrows;


class ShoppingAssistantServiceTest {

    private final ShoppingIntentService intentService =
            mock(ShoppingIntentService.class);

    private final ShoppingIntentResolver resolver =
            mock(ShoppingIntentResolver.class);

    private final ShoppingIntentCommandFactory commandFactory =
            mock(ShoppingIntentCommandFactory.class);

    private final ShoppingCommandExecutor commandExecutor =
            mock(ShoppingCommandExecutor.class);

    private final ShoppingAssistantService service =
            new ShoppingAssistantService(
                    intentService,
                    resolver,
                    commandFactory,
                    commandExecutor
            );

    @Test
    void shouldExecuteCommandsFromMultipleIntentsInOrder() {

        Long listId = 1L;

        List<ShoppingItemDraft> items = List.of(
                new ShoppingItemDraft(
                        "Tomatoes",
                        BigDecimal.valueOf(3),
                        Unit.PIECE
                )
        );

        List<ExecutableShoppingIntent> intents = List.of(
                new ExecutableShoppingIntent(
                        ShoppingIntentType.REMOVE_ITEM,
                        null,
                        5L
                ),
                new ExecutableShoppingIntent(
                        ShoppingIntentType.ADD_ITEMS,
                        items,
                        null
                ),
                new ExecutableShoppingIntent(
                        ShoppingIntentType.MARK_AS_PURCHASED,
                        null,
                        8L
                )
        );

        ShoppingCommand removeCommand =
                mock(ShoppingCommand.class);

        ShoppingCommand addCommand =
                mock(ShoppingCommand.class);

        ShoppingCommand purchaseCommand =
                mock(ShoppingCommand.class);

        when(commandFactory.createCommands(
                listId,
                ShoppingIntentType.REMOVE_ITEM,
                null,
                5L
        )).thenReturn(List.of(removeCommand));

        when(commandFactory.createCommands(
                listId,
                ShoppingIntentType.ADD_ITEMS,
                items,
                null
        )).thenReturn(List.of(addCommand));

        when(commandFactory.createCommands(
                listId,
                ShoppingIntentType.MARK_AS_PURCHASED,
                null,
                8L
        )).thenReturn(List.of(purchaseCommand));

        service.execute(listId, intents);

        verify(commandExecutor).executeAll(
                List.of(
                        removeCommand,
                        addCommand,
                        purchaseCommand
                )
        );

        verifyNoMoreInteractions(commandExecutor);

        verifyNoInteractions(intentService, resolver);
    }

    @Test
    void shouldNotExecuteAnyCommandsWhenFactoryRejectsIntent() {

        Long listId = 1L;

        List<ExecutableShoppingIntent> intents = List.of(
                new ExecutableShoppingIntent(
                        ShoppingIntentType.REMOVE_ITEM,
                        null,
                        5L
                ),
                new ExecutableShoppingIntent(
                        ShoppingIntentType.REMOVE_ITEM,
                        null,
                        null
                )
        );

        ShoppingCommand removeCommand =
                mock(ShoppingCommand.class);

        when(commandFactory.createCommands(
                listId,
                ShoppingIntentType.REMOVE_ITEM,
                null,
                5L
        )).thenReturn(List.of(removeCommand));

        when(commandFactory.createCommands(
                listId,
                ShoppingIntentType.REMOVE_ITEM,
                null,
                null
        )).thenThrow(
                new IllegalArgumentException("Missing target item ID")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.execute(listId, intents)
        );

        verifyNoInteractions(commandExecutor);
    }
}