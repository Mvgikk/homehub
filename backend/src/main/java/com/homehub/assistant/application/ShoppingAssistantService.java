package com.homehub.assistant.application;

import com.homehub.assistant.application.dto.*;
import com.homehub.assistant.application.factory.ShoppingIntentCommandFactory;
import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.command.ShoppingCommand;
import com.homehub.shopping.application.command.ShoppingCommandExecutor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingAssistantService {

    private final ShoppingIntentService shoppingIntentService;
    private final ShoppingIntentResolver shoppingIntentResolver;
    private final ShoppingIntentCommandFactory shoppingIntentCommandFactory;
    private final ShoppingCommandExecutor shoppingCommandExecutor;

    public ShoppingAssistantService(
            ShoppingIntentService shoppingIntentService,
            ShoppingIntentResolver shoppingIntentResolver,
            ShoppingIntentCommandFactory shoppingIntentCommandFactory,
            ShoppingCommandExecutor shoppingCommandExecutor) {

        this.shoppingIntentService = shoppingIntentService;
        this.shoppingIntentResolver = shoppingIntentResolver;
        this.shoppingIntentCommandFactory = shoppingIntentCommandFactory;
        this.shoppingCommandExecutor = shoppingCommandExecutor;
    }

    public ResolvedShoppingIntents interpret(
            Long listId,
            String message) {

        ParsedShoppingIntents parsed =
                shoppingIntentService.recognize(message);

        List<ResolvedShoppingIntent> resolved =
                parsed.intents().stream()
                        .map(intent -> shoppingIntentResolver.resolve(
                                listId,
                                intent
                        ))
                        .toList();

        return new ResolvedShoppingIntents(resolved);
    }

    public void execute(
            Long listId,
            List<ExecutableShoppingIntent> intents) {

        validateIntents(intents);

        List<ShoppingCommand> commands = intents.stream()
                .flatMap(intent ->
                        shoppingIntentCommandFactory.createCommands(
                                listId,
                                intent.intent(),
                                intent.items(),
                                intent.targetItemId()
                        ).stream()
                )
                .toList();

        shoppingCommandExecutor.executeAll(commands);
    }

    private void validateIntents(
            List<ExecutableShoppingIntent> intents) {

        if (intents == null ||
                intents.isEmpty() ||
                intents.size() > 20) {

            throw new IllegalArgumentException(
                    "Between 1 and 20 intents are required"
            );
        }

        int totalItems = 0;

        for (ExecutableShoppingIntent intent : intents) {

            if (intent == null || intent.intent() == null) {
                throw new IllegalArgumentException(
                        "Invalid shopping intent"
                );
            }

            if (intent.intent() == ShoppingIntentType.ADD_ITEMS
                    && intent.items() != null) {

                totalItems += intent.items().size();
            }
        }

        if (totalItems > 50) {
            throw new IllegalArgumentException(
                    "Cannot add more than 50 items at once"
            );
        }
    }
}