package com.homehub.shopping.application.service;

import com.homehub.shopping.application.exception.ShoppingResourceNotFoundException;
import com.homehub.shopping.domain.model.ShoppingList;
import com.homehub.shopping.domain.repository.ShoppingListRepository;
import com.homehub.shopping.web.dto.ShoppingListResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ShoppingListService {

    private final ShoppingListRepository repository;

    public ShoppingListService(
            ShoppingListRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ShoppingListResponse createList(String name) {
        ShoppingList list =
                repository.save(new ShoppingList(name));

        return ShoppingListResponse.from(list);
    }

    @Transactional(readOnly = true)
    public List<ShoppingListResponse> getAllLists() {
        return repository.findAll().stream()
                .map(ShoppingListResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ShoppingListResponse getList(Long listId) {
        ShoppingList list = repository.findById(listId)
                .orElseThrow(() ->
                        new ShoppingResourceNotFoundException(
                                "Shopping list not found: " + listId
                        )
                );

        return ShoppingListResponse.from(list);
    }
}