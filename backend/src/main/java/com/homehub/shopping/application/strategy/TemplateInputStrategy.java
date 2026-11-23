package com.homehub.shopping.application.strategy;

import com.homehub.shopping.domain.model.Unit;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class TemplateInputStrategy implements ShoppingInputStrategy {

    @Override
    public boolean supports(ShoppingInput input) {
        return input instanceof TemplateShoppingInput;
    }

    @Override
    public List<ShoppingItemDraft> prepare(ShoppingInput input) {
        if (!(input instanceof TemplateShoppingInput templateInput)) {
            throw new IllegalArgumentException(
                    "Unsupported input for template strategy"
            );
        }

        if (templateInput.template() == null) {
            throw new IllegalArgumentException(
                    "Shopping template is required"
            );
        }

        return switch (templateInput.template()) {
            case SPAGHETTI -> spaghettiItems();
            case BREAKFAST -> breakfastItems();
            case CLEANING -> cleaningItems();
        };
    }

    private List<ShoppingItemDraft> spaghettiItems() {
        return List.of(
                item("Makaron", "500", Unit.GRAM),
                item("Mięso mielone", "500", Unit.GRAM),
                item("Passata pomidorowa", "700", Unit.GRAM),
                item("Cebula", "1", Unit.PIECE),
                item("Czosnek", "3", Unit.PIECE)
        );
    }

    private List<ShoppingItemDraft> breakfastItems() {
        return List.of(
                item("Jajka", "6", Unit.PIECE),
                item("Chleb", "1", Unit.PIECE),
                item("Masło", "200", Unit.GRAM),
                item("Mleko", "1", Unit.LITER)
        );
    }

    private List<ShoppingItemDraft> cleaningItems() {
        return List.of(
                item("Płyn do naczyń", "1", Unit.PIECE),
                item("Ręczniki papierowe", "2", Unit.PACKAGE),
                item("Worki na śmieci", "1", Unit.PACKAGE)
        );
    }

    private ShoppingItemDraft item(
            String name,
            String quantity,
            Unit unit) {

        return new ShoppingItemDraft(
                name,
                new BigDecimal(quantity),
                unit
        );
    }
}