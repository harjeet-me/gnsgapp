import dayjs from 'dayjs/esm';

import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { RecurrenceFrequency } from 'app/entities/enumerations/recurrence-frequency.model';
import { ILocation } from 'app/entities/location/location.model';
import { IProgramDefinition } from 'app/entities/program-definition/program-definition.model';

export interface IRecurringProgram {
  id: number;
  name?: string | null;
  category?: keyof typeof BookingCategory | null;
  frequency?: keyof typeof RecurrenceFrequency | null;
  startDate?: dayjs.Dayjs | null;
  endDate?: dayjs.Dayjs | null;
  startTime?: string | null;
  endTime?: string | null;
  locationText?: string | null;
  autoCreateBooking?: boolean | null;
  nextRunDate?: dayjs.Dayjs | null;
  active?: boolean | null;
  notes?: string | null;
  extraData?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  programDefinition?: Pick<IProgramDefinition, 'id' | 'nameEnglish'> | null;
  location?: Pick<ILocation, 'id' | 'name'> | null;
}

export type NewRecurringProgram = Omit<IRecurringProgram, 'id'> & { id: null };
