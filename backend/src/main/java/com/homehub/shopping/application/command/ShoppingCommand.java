package com.homehub.shopping.application.command;

import com.homehub.shopping.domain.repository.ShoppingListRepository;

public interface ShoppingCommand {

    void execute(ShoppingListRepository repository);
}