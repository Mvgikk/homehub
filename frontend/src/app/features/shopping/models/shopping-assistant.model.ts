import { ShoppingItem, Unit } from './shopping-list.model';

export type ShoppingIntentType =
  | 'ADD_ITEMS'
  | 'REMOVE_ITEM'
  | 'MARK_AS_PURCHASED'
  | 'GET_PENDING_ITEMS'
  | 'CLARIFICATION';

export interface ShoppingItemDraft {
  name: string;
  quantity: number;
  unit: Unit;
}

export interface ShoppingAssistantRequest {
  message: string;
}

export interface ResolvedShoppingIntent {
  intent: ShoppingIntentType;
  items: ShoppingItemDraft[] | null;
  targetItemId: number | null;
  pendingItems: ShoppingItem[] | null;
  message: string;
  requiresConfirmation: boolean;
}

export interface ResolvedShoppingIntents {
  intents: ResolvedShoppingIntent[];
}

export interface ExecuteShoppingIntentRequest {
  intent: ShoppingIntentType;
  items: ShoppingItemDraft[] | null;
  targetItemId: number | null;
}

export interface ExecuteShoppingIntentsRequest {
  intents: ExecuteShoppingIntentRequest[];
}