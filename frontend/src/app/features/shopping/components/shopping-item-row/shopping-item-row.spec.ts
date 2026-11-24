import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ShoppingItemRow } from './shopping-item-row';

describe('ShoppingItemRow', () => {
  let component: ShoppingItemRow;
  let fixture: ComponentFixture<ShoppingItemRow>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShoppingItemRow],
    }).compileComponents();

    fixture = TestBed.createComponent(ShoppingItemRow);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
