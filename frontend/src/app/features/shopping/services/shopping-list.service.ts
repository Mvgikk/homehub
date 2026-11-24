import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { ShoppingList } from '../models/shopping-list.model';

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
}