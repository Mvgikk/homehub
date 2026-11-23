package com.homehub.assistant.application;

import com.homehub.assistant.application.dto.*;

import org.springframework.stereotype.Service;

@Service
public class ShoppingAssistantService {

    private final ShoppingIntentService intentService;
    private final ShoppingIntentResolver resolver;

    public ShoppingAssistantService(
            ShoppingIntentService intentService,
            ShoppingIntentResolver resolver) {

        this.intentService = intentService;
        this.resolver = resolver;
    }

    public ResolvedShoppingIntent interpret(
            Long listId,
            String message) {

        ParsedShoppingIntent parsed =
                intentService.recognize(message);

        return resolver.resolve(listId, parsed);
    }
}