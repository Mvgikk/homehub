import { Component, input, output } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { ShoppingList } from '../../models/shopping-list.model';

@Component({
  selector: 'app-shopping-list-sidebar',
  imports: [FormsModule],
  templateUrl: './shopping-list-sidebar.html',
  styleUrl: './shopping-list-sidebar.scss'
})
export class ShoppingListSidebar {

  readonly shoppingLists = input.required<ShoppingList[]>();
  readonly selectedListId = input.required<number | null>();

  readonly loading = input(false);
  readonly creating = input(false);

  readonly listSelected = output<number>();
  readonly listCreated = output<string>();

  newListName = '';

  selectList(id: number): void {
    this.listSelected.emit(id);
  }

  createList(): void {
    const name = this.newListName.trim();

    if (!name || this.creating() || this.loading()) {
      return;
    }

    this.listCreated.emit(name);
    this.newListName = '';
  }
}