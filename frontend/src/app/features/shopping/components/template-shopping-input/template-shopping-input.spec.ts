import { ComponentFixture, TestBed } from '@angular/core/testing';
import { TemplateShoppingInput } from './template-shopping-input';

describe('TemplateShoppingInput', () => {
  let component: TemplateShoppingInput;
  let fixture: ComponentFixture<TemplateShoppingInput>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TemplateShoppingInput],
    }).compileComponents();

    fixture = TestBed.createComponent(TemplateShoppingInput);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
