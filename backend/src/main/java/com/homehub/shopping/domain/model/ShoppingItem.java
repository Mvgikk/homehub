package com.homehub.shopping.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class ShoppingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(
            nullable = false,
            precision = 12,
            scale = 3
    )
    private BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Unit unit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShoppingItemStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shopping_list_id")
    private ShoppingList shoppingList;

    protected ShoppingItem() {
    }

    public ShoppingItem(
            String name,
            BigDecimal quantity,
            Unit unit) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Item name cannot be empty"
            );
        }

        if (quantity == null ||
                quantity.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }

        if (unit == null) {
            throw new IllegalArgumentException(
                    "Unit is required"
            );
        }

        this.name = name.trim();
        this.quantity = quantity;
        this.unit = unit;
        this.status = ShoppingItemStatus.PENDING;
    }

    void assignTo(ShoppingList list) {
        this.shoppingList = list;
    }

    void unassign() {
        this.shoppingList = null;
    }

    public void markAsPurchased() {
        this.status = ShoppingItemStatus.PURCHASED;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public Unit getUnit() {
        return unit;
    }

    public ShoppingItemStatus getStatus() {
        return status;
    }
}