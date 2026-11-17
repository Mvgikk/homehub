package com.homehub.shopping.domain.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class ShoppingList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(
            mappedBy = "shoppingList",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ShoppingItem> items = new ArrayList<>();

    protected ShoppingList() {
    }

    public ShoppingList(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "List name cannot be empty"
            );
        }
        this.name = name.trim();
    }

    public void addItem(ShoppingItem item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "Item cannot be null"
            );
        }
        items.add(item);
        item.assignTo(this);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<ShoppingItem> getItems() {
        return List.copyOf(items);
    }
}