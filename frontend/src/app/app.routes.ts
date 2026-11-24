import { Routes } from '@angular/router';
import { ShoppingLists } from './features/shopping/pages/shopping-lists/shopping-lists';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'shopping-lists',
    pathMatch: 'full'
  },
  {
    path: 'shopping-lists',
    component: ShoppingLists
  },
  {
    path: '**',
    redirectTo: 'shopping-lists'
  }
];