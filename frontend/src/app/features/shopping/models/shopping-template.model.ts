export type ShoppingTemplate =
  | 'SPAGHETTI'
  | 'BREAKFAST'
  | 'CLEANING';

export interface AddFromTemplateRequest {
  template: ShoppingTemplate;
}

export interface ShoppingTemplateOption {
  value: ShoppingTemplate;
  label: string;
  description: string;
}