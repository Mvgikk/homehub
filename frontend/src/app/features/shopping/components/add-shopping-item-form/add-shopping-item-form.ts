import { Component, input, output } from '@angular/core';
import { FormsModule } from '@angular/forms';

import {
  AddShoppingItemRequest,
  Unit
} from '../../models/shopping-list.model';

import {
  SHOPPING_UNITS,
  UNIT_LABELS
} from '../../models/shopping-unit.constants';

@Component({
  selector: 'app-add-shopping-item-form',
  imports: [FormsModule],
  templateUrl: './add-shopping-item-form.html',
  styleUrl: './add-shopping-item-form.scss'
})
export class AddShoppingItemForm {

  readonly adding = input(false);
  readonly disabled = input(false);

  readonly itemAdded = output<AddShoppingItemRequest>();

  readonly units = SHOPPING_UNITS;
  readonly unitLabels = UNIT_LABELS;

  name = '';
  quantity: number | null = 1;
  unit: Unit = 'PIECE';

  addItem(): void {
    const name = this.name.trim();
    const quantity = this.quantity;

    if (
      !name ||
      quantity === null ||
      !Number.isFinite(quantity) ||
      quantity <= 0 ||
      this.adding() ||
      this.disabled()
    ) {
      return;
    }

    this.itemAdded.emit({
      name,
      quantity,
      unit: this.unit
    });

    this.resetForm();
  }

  private resetForm(): void {
    this.name = '';
    this.quantity = 1;
    this.unit = 'PIECE';
  }
}