package com.homehub.assistant.web;

import com.homehub.assistant.application.ShoppingAssistantService;
import com.homehub.assistant.application.dto.ResolvedShoppingIntent;
import com.homehub.assistant.web.dto.ShoppingAssistantRequest;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shopping-lists/{listId}/assistant")
public class ShoppingAssistantController {

    private final ShoppingAssistantService service;

    public ShoppingAssistantController(
            ShoppingAssistantService service) {
        this.service = service;
    }

    @PostMapping("/interpret")
    public ResolvedShoppingIntent interpret(
            @PathVariable Long listId,
            @Valid @RequestBody ShoppingAssistantRequest request) {

        return service.interpret(listId, request.message());
    }
}