import {
  Component,
  computed,
  input,
  output
} from '@angular/core';

import {
  ShoppingList,
  AddShoppingItemRequest
} from '../../models/shopping-list.model';

import { ShoppingItemRow } from '../shopping-item-row/shopping-item-row';
import { AddShoppingItemForm } from '../add-shopping-item-form/add-shopping-item-form';
import { ShoppingAssistant } from '../shopping-assistant/shopping-assistant';

import {
  TemplateShoppingInput
} from '../template-shopping-input/template-shopping-input';

import {
  ShoppingTemplate
} from '../../models/shopping-template.model';

@Component({
  selector: 'app-shopping-list-details',
  imports: [
    ShoppingItemRow,
    AddShoppingItemForm,
    ShoppingAssistant,
    TemplateShoppingInput
  ],
  templateUrl: './shopping-list-details.html',
  styleUrl: './shopping-list-details.scss'
})
export class ShoppingListDetails {

  readonly shoppingList = input.required<ShoppingList | null>();

  readonly loading = input(false);
  readonly addingItem = input(false);
  readonly updatingItem = input(false);
  readonly addingTemplate = input(false);

  readonly itemAdded = output<AddShoppingItemRequest>();
  readonly itemPurchased = output<number>();
  readonly itemRemoved = output<number>();
  readonly assistantActionsExecuted = output<void>();
  readonly templateAdded = output<ShoppingTemplate>();

  readonly busy = computed(() =>
    this.loading() ||
    this.addingItem() ||
    this.updatingItem() ||
    this.addingTemplate()
  );

  readonly purchasedCount = computed(() =>
    this.shoppingList()?.items.filter(
      item => item.status === 'PURCHASED'
    ).length ?? 0
  );

  readonly progress = computed(() => {
    const total = this.shoppingList()?.items.length ?? 0;

    return total === 0
      ? 0
      : this.purchasedCount() / total * 100;
  });
}