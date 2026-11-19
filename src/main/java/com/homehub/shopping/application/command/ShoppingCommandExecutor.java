package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.repository.ShoppingListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShoppingCommandExecutor {

    private final ShoppingListRepository repository;

    public ShoppingCommandExecutor(
            ShoppingListRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(IShoppingCommand command) {
        command.execute(repository);
    }
}