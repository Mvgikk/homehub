import { TestBed } from '@angular/core/testing';
import { ShoppingAssistant } from './shopping-assistant';

describe('ShoppingAssistant', () => {
  let service: ShoppingAssistant;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ShoppingAssistant);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
