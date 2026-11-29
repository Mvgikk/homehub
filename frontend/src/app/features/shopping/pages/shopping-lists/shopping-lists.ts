import {
  Component,
  computed,
  inject,
  OnInit,
  signal
} from '@angular/core';

import { finalize } from 'rxjs';

import {
  ShoppingList,
  AddShoppingItemRequest
} from '../../models/shopping-list.model';

import { ShoppingListService } from '../../services/shopping-list.service';

import { ShoppingListSidebar } from '../../components/shopping-list-sidebar/shopping-list-sidebar';
import { ShoppingListDetails } from '../../components/shopping-list-details/shopping-list-details';

import {
  ShoppingTemplate
} from '../../models/shopping-template.model';

@Component({
  selector: 'app-shopping-lists',
  imports: [
    ShoppingListSidebar,
    ShoppingListDetails
  ],
  templateUrl: './shopping-lists.html',
  styleUrl: './shopping-lists.scss'
})
export class ShoppingLists implements OnInit {

  private readonly shoppingListService =
    inject(ShoppingListService);

  readonly shoppingLists = signal<ShoppingList[]>([]);
  readonly selectedListId = signal<number | null>(null);

  readonly loading = signal(false);
  readonly creating = signal(false);
  readonly addingItem = signal(false);
  readonly updatingItem = signal(false);
  readonly addingTemplate = signal(false);

  readonly error = signal<string | null>(null);

  readonly selectedList = computed(() =>
    this.shoppingLists().find(
      list => list.id === this.selectedListId()
    ) ?? null
  );

  readonly busy = computed(() =>
    this.loading() ||
    this.addingItem() ||
    this.updatingItem() ||
    this.addingTemplate()
  );

  ngOnInit(): void {
    this.loadLists();
  }

  loadLists(): void {
    this.loading.set(true);
    this.error.set(null);

    this.shoppingListService.getAllLists()
      .pipe(finalize(() => this.loading.set(false)))
      .subscribe({
        next: lists => {
          this.shoppingLists.set(lists);

          const selectedExists = lists.some(
            list => list.id === this.selectedListId()
          );

          if (!selectedExists) {
            this.selectedListId.set(
              lists[0]?.id ?? null
            );
          }
        },
        error: () => {
          this.error.set('Could not load shopping lists.');
        }
      });
  }

  selectList(id: number): void {
    this.selectedListId.set(id);
  }

  createList(name: string): void {
    if (!name.trim() || this.creating() || this.loading()) {
      return;
    }

    this.creating.set(true);
    this.error.set(null);

    this.shoppingListService.createList(name)
      .pipe(finalize(() => this.creating.set(false)))
      .subscribe({
        next: list => {
          this.shoppingLists.update(
            lists => [...lists, list]
          );

          this.selectedListId.set(list.id);
        },
        error: () => {
          this.error.set('Could not create shopping list.');
        }
      });
  }

  addItem(request: AddShoppingItemRequest): void {
    const listId = this.selectedListId();

    if (listId === null || this.busy()) {
      return;
    }

    this.addingItem.set(true);
    this.error.set(null);

    this.shoppingListService.addItem(listId, request)
      .pipe(finalize(() => this.addingItem.set(false)))
      .subscribe({
        next: () => {
          this.loadLists();
        },
        error: () => {
          this.error.set('Could not add shopping item.');
        }
      });
  }

  markItemAsPurchased(itemId: number): void {
    const listId = this.selectedListId();

    if (listId === null || this.busy()) {
      return;
    }

    this.updatingItem.set(true);
    this.error.set(null);

    this.shoppingListService
      .markItemAsPurchased(listId, itemId)
      .pipe(finalize(() => this.updatingItem.set(false)))
      .subscribe({
        next: () => {
          this.loadLists();
        },
        error: () => {
          this.error.set('Could not update shopping item.');
        }
      });
  }

  removeItem(itemId: number): void {
    const listId = this.selectedListId();

    if (listId === null || this.busy()) {
      return;
    }

    this.updatingItem.set(true);
    this.error.set(null);

    this.shoppingListService
      .removeItem(listId, itemId)
      .pipe(finalize(() => this.updatingItem.set(false)))
      .subscribe({
        next: () => {
          this.loadLists();
        },
        error: () => {
          this.error.set('Could not remove shopping item.');
        }
      });
  }

  addFromTemplate(template: ShoppingTemplate): void {

    const listId = this.selectedListId();

    if (listId === null || this.busy()) {
      return;
    }

    this.addingTemplate.set(true);
    this.error.set(null);

    this.shoppingListService
      .addFromTemplate(listId, { template })
      .pipe(
        finalize(() => this.addingTemplate.set(false))
      )
      .subscribe({
        next: () => {
          this.loadLists();
        },
        error: () => {
          this.error.set(
            'Could not add items from template.'
          );
        }
      });
  }
}