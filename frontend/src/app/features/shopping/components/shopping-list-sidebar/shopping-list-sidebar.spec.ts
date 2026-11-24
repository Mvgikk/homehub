import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ShoppingListSidebar } from './shopping-list-sidebar';

describe('ShoppingListSidebar', () => {
  let component: ShoppingListSidebar;
  let fixture: ComponentFixture<ShoppingListSidebar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShoppingListSidebar],
    }).compileComponents();

    fixture = TestBed.createComponent(ShoppingListSidebar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
