package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.model.*;
import com.homehub.shopping.domain.repository.ShoppingListRepository;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AddShoppingItemCommandTest {

    @Test
    void shouldAddItemToExistingShoppingList() {
        // Given
        ShoppingList shoppingList =
                new ShoppingList("Weekend");

        ShoppingListRepository repository =
                mock(ShoppingListRepository.class);

        when(repository.findById(1L))
                .thenReturn(Optional.of(shoppingList));

        AddShoppingItemCommand command =
                new AddShoppingItemCommand(
                        1L,
                        "Milk",
                        BigDecimal.valueOf(2),
                        Unit.LITER
                );

        // When
        command.execute(repository);

        // Then
        assertEquals(1, shoppingList.getItems().size());

        ShoppingItem item =
                shoppingList.getItems().getFirst();

        assertEquals("Milk", item.getName());
        assertEquals(
                BigDecimal.valueOf(2),
                item.getQuantity()
        );
        assertEquals(Unit.LITER, item.getUnit());
        assertEquals(
                ShoppingItemStatus.PENDING,
                item.getStatus()
        );

        verify(repository).findById(1L);
    }
}