export type ShoppingItemStatus =
  | 'PENDING'
  | 'PURCHASED'
  | 'UNAVAILABLE';

export type Unit =
  | 'PIECE'
  | 'GRAM'
  | 'KILOGRAM'
  | 'MILLILITER'
  | 'LITER'
  | 'PACKAGE';

export interface ShoppingItem {
  id: number;
  name: string;
  quantity: number;
  unit: Unit;
  status: ShoppingItemStatus;
}

export interface ShoppingList {
  id: number;
  name: string;
  items: ShoppingItem[];
}
export interface AddShoppingItemRequest {
  name: string;
  quantity: number;
  unit: Unit;
}