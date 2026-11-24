package com.homehub.assistant.application;

import com.homehub.assistant.application.dto.*;
import com.homehub.assistant.domain.ShoppingIntentType;
import com.homehub.shopping.application.strategy.*;
import com.homehub.shopping.application.service.*;
import com.homehub.shopping.domain.model.*;
import com.homehub.shopping.web.dto.*;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

@Service
public class ShoppingIntentResolver {

    private final ShoppingListService shoppingListService;
    private final ShoppingInputService shoppingInputService;

    public ShoppingIntentResolver(
            ShoppingListService shoppingListService,
            ShoppingInputService shoppingInputService) {

        this.shoppingListService = shoppingListService;
        this.shoppingInputService = shoppingInputService;
    }

    public ResolvedShoppingIntent resolve(
            Long listId,
            ParsedShoppingIntent parsed) {

        ShoppingListResponse list = shoppingListService.getList(listId);

        ShoppingIntentType intent;

        try {
            intent = ShoppingIntentType.valueOf(parsed.intent());
        } catch (IllegalArgumentException | NullPointerException e) {
            return clarification("Nie rozumiem tego polecenia.");
        }

        return switch (intent) {
            case ADD_ITEMS -> resolveAdd(parsed);

            case REMOVE_ITEM, MARK_AS_PURCHASED ->
                    resolveTarget(list, parsed, intent);

            case GET_PENDING_ITEMS ->
                    resolvePending(list);

            case CLARIFICATION ->
                    clarification(parsed.clarificationQuestion());
        };
    }

    private ResolvedShoppingIntent resolveAdd(
            ParsedShoppingIntent parsed) {

        if (parsed.items() == null
                || parsed.items().isEmpty()
                || parsed.items().size() > 50) {
            return clarification(
                    "Jakie produkty chcesz dodać?"
            );
        }

        try {
            List<ShoppingItemDraft> drafts =
                    parsed.items().stream()
                            .map(item -> new ShoppingItemDraft(
                                    item.name(),
                                    item.quantity(),
                                    Unit.valueOf(item.unit())
                            ))
                            .toList();

            List<ShoppingItemDraft> validated =
                    shoppingInputService.prepare(
                            new ManualShoppingInput(drafts)
                    );

            return new ResolvedShoppingIntent(
                    ShoppingIntentType.ADD_ITEMS,
                    validated,
                    null,
                    List.of(),
                    "Czy dodać te produkty?",
                    true
            );

        } catch (RuntimeException e) {
            return clarification(
                    "Nie udało się poprawnie rozpoznać produktów."
            );
        }
    }

    private ResolvedShoppingIntent resolveTarget(
            ShoppingListResponse list,
            ParsedShoppingIntent parsed,
            ShoppingIntentType intent) {

        String target = parsed.targetItemName();

        if (target == null || target.isBlank()) {
            return clarification(
                    "Który produkt masz na myśli?"
            );
        }

        List<ShoppingItemResponse> matches =
                list.items().stream()
                        .filter(item -> normalize(item.name())
                                .equals(normalize(target)))
                        .toList();

        if (matches.isEmpty()) {
            return clarification(
                    "Nie znalazłem produktu: " + target
            );
        }

        if (matches.size() > 1) {
            return clarification(
                    "Na liście jest kilka produktów o nazwie "
                            + target + ". Wybierz właściwy."
            );
        }

        ShoppingItemResponse item = matches.getFirst();

        if (intent == ShoppingIntentType.MARK_AS_PURCHASED
                && item.status() == ShoppingItemStatus.PURCHASED) {
            return clarification(
                    "Ten produkt jest już oznaczony jako kupiony."
            );
        }

        String message = intent == ShoppingIntentType.REMOVE_ITEM
                ? "Czy usunąć produkt " + item.name() + "?"
                : "Czy oznaczyć " + item.name() + " jako kupiony?";

        return new ResolvedShoppingIntent(
                intent,
                List.of(),
                item.id(),
                List.of(),
                message,
                true
        );
    }

    private ResolvedShoppingIntent resolvePending(
            ShoppingListResponse list) {

        List<ShoppingItemResponse> pending =
                list.items().stream()
                        .filter(item ->
                                item.status() == ShoppingItemStatus.PENDING)
                        .toList();

        return new ResolvedShoppingIntent(
                ShoppingIntentType.GET_PENDING_ITEMS,
                List.of(),
                null,
                pending,
                pending.isEmpty()
                        ? "Nie ma produktów do kupienia."
                        : "Oto produkty, które zostały do kupienia.",
                false
        );
    }

    private ResolvedShoppingIntent clarification(String message) {
        return new ResolvedShoppingIntent(
                ShoppingIntentType.CLARIFICATION,
                List.of(),
                null,
                List.of(),
                message == null || message.isBlank()
                        ? "Doprecyzuj polecenie."
                        : message,
                false
        );
    }

    private String normalize(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }
}