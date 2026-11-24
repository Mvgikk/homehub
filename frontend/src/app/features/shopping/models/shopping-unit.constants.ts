import { Unit } from './shopping-list.model';

export const UNIT_LABELS: Record<Unit, string> = {
  PIECE: 'pcs.',
  GRAM: 'g',
  KILOGRAM: 'kg',
  MILLILITER: 'ml',
  LITER: 'l',
  PACKAGE: 'pkg.'
};

export const SHOPPING_UNITS: Unit[] = [
  'PIECE',
  'GRAM',
  'KILOGRAM',
  'MILLILITER',
  'LITER',
  'PACKAGE'
];