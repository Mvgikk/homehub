import {
  Component,
  computed,
  inject,
  OnInit,
  signal
} from '@angular/core';

import { FormsModule } from '@angular/forms';
import { finalize } from 'rxjs';

import { ShoppingList, Unit } from '../../models/shopping-list.model';
import { ShoppingListService } from '../../services/shopping-list.service';

@Component({
  selector: 'app-shopping-lists',
  imports: [FormsModule],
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
  readonly error = signal<string | null>(null);

  newListName = '';

  readonly addingItem = signal(false);
  readonly updatingItem = signal(false);

  newItemName = '';
  newItemQuantity = 1;
  newItemUnit: Unit = 'PIECE';

  readonly units: Unit[] = [
    'PIECE',
    'GRAM',
    'KILOGRAM',
    'MILLILITER',
    'LITER',
    'PACKAGE'
  ];

  readonly selectedList = computed(() =>
    this.shoppingLists().find(
      list => list.id === this.selectedListId()
    ) ?? null
  );

  readonly purchasedCount = computed(() =>
    this.selectedList()?.items.filter(
      item => item.status === 'PURCHASED'
    ).length ?? 0
  );

  readonly progress = computed(() => {
    const total = this.selectedList()?.items.length ?? 0;

    return total === 0
      ? 0
      : this.purchasedCount() / total * 100;
  });

  readonly unitLabels: Record<Unit, string> = {
    PIECE: 'szt.',
    GRAM: 'g',
    KILOGRAM: 'kg',
    MILLILITER: 'ml',
    LITER: 'l',
    PACKAGE: 'opak.'
  };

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
          this.error.set(
            'Could not load shopping lists.'
          );
        }
      });
  }

  selectList(id: number): void {
    this.selectedListId.set(id);
  }

  createList(): void {
    const name = this.newListName.trim();

    if (!name || this.creating()) {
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
          this.newListName = '';
        },
        error: () => {
          this.error.set(
            'Could not create shopping list.'
          );
        }
      });
  }

  //TODO: Refactor to not load all lists after each item operation, but only update the specific list in the signal.
  
  addItem(): void {
    const listId = this.selectedListId();
    const name = this.newItemName.trim();
    const quantity = this.newItemQuantity;

    if (
      listId === null ||
      !name ||
      !Number.isFinite(quantity) ||
      quantity <= 0 ||
      this.addingItem()
    ) {
      return;
    }

    this.addingItem.set(true);
    this.error.set(null);

    this.shoppingListService.addItem(listId, {
      name,
      quantity,
      unit: this.newItemUnit
    })
      .pipe(finalize(() => this.addingItem.set(false)))
      .subscribe({
        next: () => {
          this.newItemName = '';
          this.newItemQuantity = 1;
          this.newItemUnit = 'PIECE';

          this.loadLists();
        },
        error: () => {
          this.error.set('Could not add shopping item.');
        }
      });
  }

  markItemAsPurchased(itemId: number): void {
    const listId = this.selectedListId();

    if (listId === null || this.updatingItem()) {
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

    if (listId === null || this.updatingItem()) {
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
}