package com.homehub.shopping.application.service;

import com.homehub.shopping.domain.model.*;
import com.homehub.shopping.domain.repository.ShoppingListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.homehub.shopping.web.dto.ShoppingListResponse;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ShoppingListService {

    private final ShoppingListRepository repository;

    public ShoppingListService(
            ShoppingListRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ShoppingList createList(String name) {
        return repository.save(new ShoppingList(name));
    }

    @Transactional(readOnly = true)
    public List<ShoppingListResponse> getAllLists() {
        return repository.findAll().stream()
                .map(ShoppingListResponse::from)
                .toList();
    }

    @Transactional
    public void addItem(
            Long listId,
            String name,
            BigDecimal quantity,
            Unit unit) {

        ShoppingList list = repository.findById(listId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Shopping list not found: " + listId
                        )
                );

        ShoppingItem item =
                new ShoppingItem(name, quantity, unit);

        list.addItem(item);
    }
}