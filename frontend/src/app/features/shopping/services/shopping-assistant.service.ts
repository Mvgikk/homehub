import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  ShoppingAssistantRequest,
  ResolvedShoppingIntents,
  ExecuteShoppingIntentsRequest
} from '../models/shopping-assistant.model';

@Injectable({
  providedIn: 'root'
})
export class ShoppingAssistantService {

  private readonly http = inject(HttpClient);
  private readonly apiUrl = '/api/shopping-lists';

  interpret(
    listId: number,
    message: string
  ): Observable<ResolvedShoppingIntents> {

    const request: ShoppingAssistantRequest = {
      message
    };

    return this.http.post<ResolvedShoppingIntents>(
      `${this.apiUrl}/${listId}/assistant/interpret`,
      request
    );
  }

  execute(
    listId: number,
    request: ExecuteShoppingIntentsRequest
  ): Observable<void> {

    return this.http.post<void>(
      `${this.apiUrl}/${listId}/assistant/execute`,
      request
    );
  }
}