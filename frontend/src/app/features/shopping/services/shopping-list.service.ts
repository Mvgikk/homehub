import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  ShoppingList,
  AddShoppingItemRequest
} from '../models/shopping-list.model';

import {
  AddFromTemplateRequest
} from '../models/shopping-template.model';

@Injectable({
  providedIn: 'root'
})
export class ShoppingListService {

  private readonly http = inject(HttpClient);
  private readonly apiUrl = '/api/shopping-lists';

  getAllLists(): Observable<ShoppingList[]> {
    return this.http.get<ShoppingList[]>(this.apiUrl);
  }

  createList(name: string): Observable<ShoppingList> {
    return this.http.post<ShoppingList>(
      this.apiUrl,
      { name }
    );
  }

  addItem(
    listId: number,
    request: AddShoppingItemRequest
  ): Observable<void> {
    return this.http.post<void>(
      `${this.apiUrl}/${listId}/items`,
      request
    );
  }

  markItemAsPurchased(
    listId: number,
    itemId: number
  ): Observable<void> {
    return this.http.patch<void>(
      `${this.apiUrl}/${listId}/items/${itemId}/purchase`,
      null
    );
  }

  removeItem(
    listId: number,
    itemId: number
  ): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${listId}/items/${itemId}`
    );
  }

  addFromTemplate(
    listId: number,
    request: AddFromTemplateRequest
  ): Observable<void> {

    return this.http.post<void>(
      `${this.apiUrl}/${listId}/items/from-template`,
      request
    );
  }
  
}