import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ShoppingListDetails } from './shopping-list-details';

describe('ShoppingListDetails', () => {
  let component: ShoppingListDetails;
  let fixture: ComponentFixture<ShoppingListDetails>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShoppingListDetails],
    }).compileComponents();

    fixture = TestBed.createComponent(ShoppingListDetails);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
