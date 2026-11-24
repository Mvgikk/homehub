import { Component, input, output } from '@angular/core';

import { ShoppingItem } from '../../models/shopping-list.model';
import { UNIT_LABELS } from '../../models/shopping-unit.constants';

@Component({
  selector: 'app-shopping-item-row',
  templateUrl: './shopping-item-row.html',
  styleUrl: './shopping-item-row.scss'
})
export class ShoppingItemRow {

  readonly item = input.required<ShoppingItem>();
  readonly disabled = input(false);

  readonly itemPurchased = output<number>();
  readonly itemRemoved = output<number>();

  readonly unitLabels = UNIT_LABELS;

  markAsPurchased(): void {
    if (this.disabled() || this.item().status !== 'PENDING') {
      return;
    }

    this.itemPurchased.emit(this.item().id);
  }

  removeItem(): void {
    if (!this.disabled()) {
      this.itemRemoved.emit(this.item().id);
    }
  }
}