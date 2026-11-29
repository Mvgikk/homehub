import {
  Component,
  computed,
  inject,
  input,
  output,
  signal,
  linkedSignal,
  DestroyRef
} from '@angular/core';

import { FormsModule } from '@angular/forms';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { finalize } from 'rxjs';

import {
  ResolvedShoppingIntent,
  ShoppingIntentType,
  ExecuteShoppingIntentsRequest
} from '../../models/shopping-assistant.model';

import { ShoppingItem } from '../../models/shopping-list.model';
import { UNIT_LABELS } from '../../models/shopping-unit.constants';

import {
  ShoppingAssistantService
} from '../../services/shopping-assistant.service';

interface SelectableShoppingIntent {
  intent: ResolvedShoppingIntent;
  selected: boolean;
}

@Component({
  selector: 'app-shopping-assistant',
  imports: [FormsModule],
  templateUrl: './shopping-assistant.html',
  styleUrl: './shopping-assistant.scss'
})
export class ShoppingAssistant {

  private readonly shoppingAssistantService =
    inject(ShoppingAssistantService);

  private readonly destroyRef = inject(DestroyRef);

  readonly listId = input.required<number>();
  readonly shoppingItems = input.required<ShoppingItem[]>();
  readonly disabled = input(false);

  readonly actionsExecuted = output<void>();

  readonly interpreting = signal(false);
  readonly executing = signal(false);

  readonly error = linkedSignal({
    source: () => this.listId(),
    computation: (): string | null => null
  });

  readonly success = linkedSignal({
    source: () => this.listId(),
    computation: (): string | null => null
  });

  readonly message = linkedSignal({
    source: () => this.listId(),
    computation: () => ''
  });

  readonly results = linkedSignal({
    source: () => this.listId(),
    computation: (): SelectableShoppingIntent[] => []
  });

  readonly unitLabels = UNIT_LABELS;

  readonly intentLabels: Record<ShoppingIntentType, string> = {
    ADD_ITEMS: 'Add items',
    REMOVE_ITEM: 'Remove item',
    MARK_AS_PURCHASED: 'Mark as purchased',
    GET_PENDING_ITEMS: 'Pending items',
    CLARIFICATION: 'Clarification needed'
  };

  readonly busy = computed(() =>
    this.interpreting() || this.executing()
  );

  readonly selectedCount = computed(() =>
    this.results().filter(result =>
      result.selected &&
      this.isExecutable(result.intent)
    ).length
  );

  interpret(): void {
    const message = this.message().trim();
    const listId = this.listId();

    if (!message || this.busy() || this.disabled()) {
      return;
    }

    this.interpreting.set(true);
    this.error.set(null);
    this.success.set(null);
    this.results.set([]);

    this.shoppingAssistantService
      .interpret(listId, message)
      .pipe(
        takeUntilDestroyed(this.destroyRef),
        finalize(() => this.interpreting.set(false))
      )
      .subscribe({
        next: response => {

          if (this.listId() !== listId) {
            return;
          }

          this.results.set(
            response.intents.map(intent => ({
              intent,
              selected: this.isExecutable(intent)
            }))
          );
        },
        error: () => {
          if (this.listId() === listId) {
            this.error.set(
              'Could not interpret your message.'
            );
          }
        }
      });
  }

  isExecutable(intent: ResolvedShoppingIntent): boolean {

    if (!intent.requiresConfirmation) {
      return false;
    }

    return intent.intent === 'ADD_ITEMS' ||
      intent.intent === 'REMOVE_ITEM' ||
      intent.intent === 'MARK_AS_PURCHASED';
  }

  toggleSelection(index: number): void {

    if (this.busy() || this.disabled()) {
      return;
    }

    this.results.update(results =>
      results.map((result, i) =>
        i === index && this.isExecutable(result.intent)
          ? { ...result, selected: !result.selected }
          : result
      )
    );
  }

  execute(): void {

    if (
      this.busy() ||
      this.disabled() ||
      this.selectedCount() === 0
    ) {
      return;
    }

    const listId = this.listId();

    const request: ExecuteShoppingIntentsRequest = {
      intents: this.results()
        .filter(result =>
          result.selected &&
          this.isExecutable(result.intent)
        )
        .map(({ intent }) => ({
          intent: intent.intent,
          items: intent.items,
          targetItemId: intent.targetItemId
        }))
    };

    this.executing.set(true);
    this.error.set(null);
    this.success.set(null);

    this.shoppingAssistantService
      .execute(listId, request)
      .pipe(
        takeUntilDestroyed(this.destroyRef),
        finalize(() => this.executing.set(false))
      )
      .subscribe({
        next: () => {
          if (this.listId() === listId) {
            this.results.set([]);
            this.message.set('');
            this.success.set(
              'Shopping actions executed successfully.'
            );
          }

          this.actionsExecuted.emit();
        },
        error: () => {
          if (this.listId() === listId) {
            this.error.set(
              'Could not execute shopping actions. Refresh the list before retrying.'
            );
          }
        }
      });
  }

  getTargetItemName(itemId: number | null): string {

    return this.shoppingItems().find(
      item => item.id === itemId
    )?.name ?? `Item #${itemId}`;
  }

  clearResults(): void {

    if (this.busy()) {
      return;
    }

    this.results.set([]);
    this.error.set(null);
    this.success.set(null);
  }
}