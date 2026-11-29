import {
  Component,
  input,
  output,
  signal
} from '@angular/core';

import {
  ShoppingTemplate,
  ShoppingTemplateOption
} from '../../models/shopping-template.model';

@Component({
  selector: 'app-template-shopping-input',
  templateUrl: './template-shopping-input.html',
  styleUrl: './template-shopping-input.scss'
})
export class TemplateShoppingInput {

  readonly adding = input(false);
  readonly disabled = input(false);

  readonly templateAdded = output<ShoppingTemplate>();

  readonly selectedTemplate =
    signal<ShoppingTemplate | null>(null);

  readonly templates: ShoppingTemplateOption[] = [
    {
      value: 'SPAGHETTI',
      label: 'Spaghetti',
      description: 'Ingredients for a pasta dinner'
    },
    {
      value: 'BREAKFAST',
      label: 'Breakfast',
      description: 'Everyday breakfast essentials'
    },
    {
      value: 'CLEANING',
      label: 'Cleaning',
      description: 'Household cleaning supplies'
    }
  ];

  selectTemplate(template: ShoppingTemplate): void {

    if (this.adding() || this.disabled()) {
      return;
    }

    this.selectedTemplate.set(template);
  }

  addTemplate(): void {

    const template = this.selectedTemplate();

    if (
      template === null ||
      this.adding() ||
      this.disabled()
    ) {
      return;
    }

    this.templateAdded.emit(template);
  }
}