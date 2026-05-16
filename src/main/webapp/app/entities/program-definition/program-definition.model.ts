import { BookingCategory } from 'app/entities/enumerations/booking-category.model';

export interface IProgramDefinition {
  id: number;
  category?: keyof typeof BookingCategory | null;
  nameEnglish?: string | null;
  namePunjabi?: string | null;
  defaultDurationMinutes?: number | null;
  defaultRate?: number | null;
  active?: boolean | null;
  notes?: string | null;
}

export type NewProgramDefinition = Omit<IProgramDefinition, 'id'> & { id: null };
