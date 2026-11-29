import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ShoppingAssistant } from './shopping-assistant';

describe('ShoppingAssistant', () => {
  let component: ShoppingAssistant;
  let fixture: ComponentFixture<ShoppingAssistant>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShoppingAssistant],
    }).compileComponents();

    fixture = TestBed.createComponent(ShoppingAssistant);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
