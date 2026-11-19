package com.homehub.shopping.web;

import com.homehub.shopping.application.command.*;
import com.homehub.shopping.application.service.ShoppingListService;
import com.homehub.shopping.web.dto.*;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shopping-lists")
public class ShoppingListController {

    private final ShoppingListService service;
    private final ShoppingCommandExecutor commandExecutor;

    public ShoppingListController(
            ShoppingListService service,
            ShoppingCommandExecutor commandExecutor) {
        this.service = service;
        this.commandExecutor = commandExecutor;
    }

    @GetMapping
    public List<ShoppingListResponse> getLists() {
        return service.getAllLists();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingListResponse createList(
            @Valid @RequestBody
            CreateShoppingListRequest request) {

        return service.createList(request.name());
    }

    @PostMapping("/{listId}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public void addItem(
            @PathVariable Long listId,
            @Valid @RequestBody
            AddShoppingItemRequest request) {

        IShoppingCommand command = new AddShoppingItemCommand(
                listId,
                request.name(),
                request.quantity(),
                request.unit()
        );

        commandExecutor.execute(command);
    }

    @PatchMapping("/{listId}/items/{itemId}/purchase")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void markAsPurchased(
            @PathVariable Long listId,
            @PathVariable Long itemId) {

        IShoppingCommand command =
                new MarkItemAsPurchasedCommand(listId, itemId);

        commandExecutor.execute(command);
    }

    @DeleteMapping("/{listId}/items/{itemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeItem(
            @PathVariable Long listId,
            @PathVariable Long itemId) {

        IShoppingCommand command =
                new RemoveShoppingItemCommand(listId, itemId);

        commandExecutor.execute(command);
    }
}