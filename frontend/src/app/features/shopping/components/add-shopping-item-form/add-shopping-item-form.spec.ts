import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AddShoppingItemForm } from './add-shopping-item-form';

describe('AddShoppingItemForm', () => {
  let component: AddShoppingItemForm;
  let fixture: ComponentFixture<AddShoppingItemForm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddShoppingItemForm],
    }).compileComponents();

    fixture = TestBed.createComponent(AddShoppingItemForm);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
