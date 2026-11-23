package com.homehub.shopping.web;

import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.strategy.*;
import com.homehub.shopping.application.service.ShoppingInputService;
import com.homehub.shopping.application.service.ShoppingListService;
import com.homehub.shopping.web.dto.*;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shopping-lists")
public class ShoppingListController {

    private final ShoppingListService shoppingListService;
    private final ShoppingCommandExecutor shoppingCommandExecutor;
    private final ShoppingInputService shoppingInputService;

    public ShoppingListController(
            ShoppingListService shoppingListService,
            ShoppingCommandExecutor shoppingCommandExecutor,
            ShoppingInputService shoppingInputService) {

        this.shoppingListService = shoppingListService;
        this.shoppingCommandExecutor = shoppingCommandExecutor;
        this.shoppingInputService = shoppingInputService;
    }

    @GetMapping
    public List<ShoppingListResponse> getLists() {
        return shoppingListService.getAllLists();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingListResponse createList(
            @Valid @RequestBody
            CreateShoppingListRequest request) {

        return shoppingListService.createList(request.name());
    }

    @PostMapping("/{listId}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public void addItem(
            @PathVariable Long listId,
            @Valid @RequestBody AddShoppingItemRequest request) {

        ShoppingItemDraft item = new ShoppingItemDraft(
                request.name(),
                request.quantity(),
                request.unit()
        );

        shoppingInputService.addItems(
                listId,
                new ManualShoppingInput(List.of(item))
        );
    }

    @PostMapping("/{listId}/items/batch")
    @ResponseStatus(HttpStatus.CREATED)
    public void addItems(
            @PathVariable Long listId,
            @Valid @RequestBody AddShoppingItemsRequest request) {

        List<ShoppingItemDraft> items = request.items().stream()
                .map(item -> new ShoppingItemDraft(
                        item.name(),
                        item.quantity(),
                        item.unit()
                ))
                .toList();

        shoppingInputService.addItems(
                listId,
                new ManualShoppingInput(items)
        );
    }

    @PostMapping("/{listId}/items/from-template")
    @ResponseStatus(HttpStatus.CREATED)
    public void addFromTemplate(
            @PathVariable Long listId,
            @Valid @RequestBody AddShoppingTemplateRequest request) {

        shoppingInputService.addItems(
                listId,
                new TemplateShoppingInput(request.template())
        );
    }

    @PatchMapping("/{listId}/items/{itemId}/purchase")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void markAsPurchased(
            @PathVariable Long listId,
            @PathVariable Long itemId) {

        ShoppingCommand command =
                new MarkItemAsPurchasedCommand(listId, itemId);

        shoppingCommandExecutor.execute(command);
    }

    @DeleteMapping("/{listId}/items/{itemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeItem(
            @PathVariable Long listId,
            @PathVariable Long itemId) {

        ShoppingCommand command =
                new RemoveShoppingItemCommand(listId, itemId);

        shoppingCommandExecutor.execute(command);
    }

    @PostMapping("/{listId}/items/interpret")
    public List<ShoppingItemDraft> interpretText(
            @PathVariable Long listId,
            @Valid @RequestBody InterpretShoppingTextRequest request) {

        return shoppingInputService.prepare(
                new NaturalLanguageShoppingInput(request.message())
        );
    }
}