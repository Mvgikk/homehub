package com.homehub.shopping.domain.repository;

import com.homehub.shopping.domain.model.ShoppingList;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShoppingListRepository
        extends JpaRepository<ShoppingList, Long> {

    @Override
    @EntityGraph(attributePaths = {"items"})
    List<ShoppingList> findAll();
}