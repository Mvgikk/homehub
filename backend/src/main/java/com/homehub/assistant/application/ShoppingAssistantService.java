package com.homehub.assistant.application;

import com.homehub.assistant.application.dto.*;
import com.homehub.assistant.application.factory.ShoppingIntentCommandFactory;
import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.command.ShoppingCommand;
import com.homehub.shopping.application.command.ShoppingCommandExecutor;
import com.homehub.shopping.application.strategy.ShoppingItemDraft;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingAssistantService {

    private final ShoppingIntentService intentService;
    private final ShoppingIntentResolver resolver;
    private final ShoppingIntentCommandFactory commandFactory;
    private final ShoppingCommandExecutor commandExecutor;

    public ShoppingAssistantService(
            ShoppingIntentService intentService,
            ShoppingIntentResolver resolver,
            ShoppingIntentCommandFactory commandFactory,
            ShoppingCommandExecutor commandExecutor) {

        this.intentService = intentService;
        this.resolver = resolver;
        this.commandFactory = commandFactory;
        this.commandExecutor = commandExecutor;
    }

    public ResolvedShoppingIntent interpret(
            Long listId,
            String message) {

        ParsedShoppingIntent parsed =
                intentService.recognize(message);

        return resolver.resolve(listId, parsed);
    }

    public void execute(
            Long listId,
            ShoppingIntentType intent,
            List<ShoppingItemDraft> items,
            Long targetItemId) {

        List<ShoppingCommand> commands =
                commandFactory.createCommands(
                        listId,
                        intent,
                        items,
                        targetItemId
                );

        commandExecutor.executeAll(commands);
    }
}