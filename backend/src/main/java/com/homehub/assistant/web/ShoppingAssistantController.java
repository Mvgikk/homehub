package com.homehub.assistant.web;

import com.homehub.assistant.application.ShoppingAssistantService;
import com.homehub.assistant.application.dto.ExecutableShoppingIntent;
import com.homehub.assistant.application.dto.ResolvedShoppingIntents;
import com.homehub.assistant.web.dto.ShoppingAssistantRequest;
import com.homehub.assistant.web.dto.ExecuteShoppingIntentsRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shopping-lists/{listId}/assistant")
public class ShoppingAssistantController {

    private final ShoppingAssistantService service;

    public ShoppingAssistantController(
            ShoppingAssistantService service) {

        this.service = service;
    }

    @PostMapping("/interpret")
    public ResolvedShoppingIntents interpret(
            @PathVariable Long listId,
            @Valid @RequestBody ShoppingAssistantRequest request) {

        return service.interpret(
                listId,
                request.message()
        );
    }

    @PostMapping("/execute")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void execute(
            @PathVariable Long listId,
            @Valid @RequestBody ExecuteShoppingIntentsRequest request) {

        List<ExecutableShoppingIntent> intents =
                request.intents().stream()
                        .map(intent -> new ExecutableShoppingIntent(
                                intent.intent(),
                                intent.items(),
                                intent.targetItemId()
                        ))
                        .toList();

        service.execute(listId, intents);
    }
}