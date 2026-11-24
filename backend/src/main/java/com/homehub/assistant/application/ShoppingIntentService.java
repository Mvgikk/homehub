package com.homehub.assistant.application;


import com.homehub.assistant.application.dto.ParsedShoppingIntents;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import java.util.Objects;

@Service
public class ShoppingIntentService {

    private static final String SYSTEM_PROMPT = """
        You are a shopping list assistant.

        Analyze the user's message and identify all shopping
        intents expressed in it.

        A single message may contain multiple independent
        shopping intents.

        Supported intents:

        - ADD_ITEMS: add one or more shopping items.
        - REMOVE_ITEM: remove an existing shopping item.
        - MARK_AS_PURCHASED: mark an existing item as purchased.
        - GET_PENDING_ITEMS: retrieve items that still need
          to be purchased.
        - CLARIFICATION: the request is unclear or unsupported.

        Rules:

        1. Return all recognized intents in the order in which
           the user expressed them.

        2. Group consecutive additions into one ADD_ITEMS intent.

        3. Each REMOVE_ITEM intent must target exactly one item.

        4. Each MARK_AS_PURCHASED intent must target exactly
           one item.

        5. If the user wants to remove or mark multiple items,
           create a separate intent for each item.

        6. Preserve product names in the user's language.

        7. Do not invent products or operations that were not
           requested.

        8. For ADD_ITEMS, use the following units:
           PIECE, GRAM, KILOGRAM, MILLILITER, LITER, PACKAGE.

        9. If no quantity or unit is specified for an added
           item, use quantity 1 and unit PIECE.

        10. If part of the request cannot be understood,
            return a CLARIFICATION intent for that part.

        11. Never invent database IDs.

        12. Return only the structured response matching
            the requested schema.

        13. Return no more than 20 intents and no more than
            50 added products in total.
        """;

    private final ChatClient chatClient;

    public ShoppingIntentService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public ParsedShoppingIntents recognize(String message) {

        ParsedShoppingIntents result = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .entity(
                        ParsedShoppingIntents.class,
                        spec -> spec.useProviderStructuredOutput()
                );

        if (result == null ||
                result.intents() == null ||
                result.intents().isEmpty()) {

            throw new IllegalStateException(
                    "No shopping intents recognized"
            );
        }

        if (result.intents().size() > 20) {
            throw new IllegalStateException(
                    "Too many shopping intents"
            );
        }

        if (result.intents().stream().anyMatch(Objects::isNull)) {
            throw new IllegalStateException(
                    "Invalid shopping intent"
            );
        }

        return result;
    }
}