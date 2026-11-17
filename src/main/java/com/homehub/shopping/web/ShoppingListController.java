package com.homehub.shopping.web;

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

    public ShoppingListController(
            ShoppingListService service) {
        this.service = service;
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

        return ShoppingListResponse.from(
                service.createList(request.name())
        );
    }

    @PostMapping("/{listId}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public void addItem(
            @PathVariable Long listId,
            @Valid @RequestBody
            AddShoppingItemRequest request) {

        service.addItem(
                listId,
                request.name(),
                request.quantity(),
                request.unit()
        );
    }
}