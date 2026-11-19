package com.homehub.shopping.application.command;

import com.homehub.shopping.application.exception.ShoppingResourceNotFoundException;
import com.homehub.shopping.domain.model.*;
import com.homehub.shopping.domain.repository.ShoppingListRepository;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MarkItemAsPurchasedCommandTest {

    @Test
    void shouldThrowExceptionWhenItemNotFound() {
        // Given
        ShoppingList list = new ShoppingList("Weekend");

        ShoppingListRepository repository =
                mock(ShoppingListRepository.class);

        when(repository.findById(1L))
                .thenReturn(Optional.of(list));

        MarkItemAsPurchasedCommand command =
                new MarkItemAsPurchasedCommand(1L, 999L);

        // When & Then
        assertThrows(
                ShoppingResourceNotFoundException.class,
                () -> command.execute(repository)
        );

        verify(repository).findById(1L);
    }
}