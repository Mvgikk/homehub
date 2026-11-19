package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.repository.ShoppingListRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    @Transactional
    public void executeAll(
            List<? extends IShoppingCommand> commands) {

        for (IShoppingCommand command : commands) {
            command.execute(repository);
        }
    }
}