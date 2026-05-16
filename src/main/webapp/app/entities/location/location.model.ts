import { LocationCategory } from 'app/entities/enumerations/location-category.model';

export interface ILocation {
  id: number;
  category?: keyof typeof LocationCategory | null;
  name?: string | null;
  address?: string | null;
  active?: boolean | null;
  notes?: string | null;
}

export type NewLocation = Omit<ILocation, 'id'> & { id: null };
