import dayjs from 'dayjs/esm';

import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { BookingStatus } from 'app/entities/enumerations/booking-status.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { ILocation } from 'app/entities/location/location.model';
import { IProgramDefinition } from 'app/entities/program-definition/program-definition.model';

export interface IBooking {
  id: number;
  referenceNo?: string | null;
  externalRefNo?: string | null;
  category?: keyof typeof BookingCategory | null;
  title?: string | null;
  requesterName?: string | null;
  contactPerson?: string | null;
  phone?: string | null;
  email?: string | null;
  bookingDate?: dayjs.Dayjs | null;
  startTime?: dayjs.Dayjs | null;
  endTime?: dayjs.Dayjs | null;
  durationMinutes?: number | null;
  status?: keyof typeof BookingStatus | null;
  locationText?: string | null;
  address?: string | null;
  amount?: number | null;
  depositPaid?: number | null;
  balanceDue?: number | null;
  paymentStatus?: string | null;
  receiptNo?: string | null;
  sourceChannel?: string | null;
  specialInstructions?: string | null;
  internalNotes?: string | null;
  confirmationText?: string | null;
  extraData?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  lastModifiedBy?: string | null;
  archived?: boolean | null;
  programDefinition?: Pick<IProgramDefinition, 'id' | 'nameEnglish'> | null;
  location?: Pick<ILocation, 'id' | 'name'> | null;
  assignedGranthi?: Pick<IGranthiSingh, 'id' | 'fullName'> | null;
}

export type NewBooking = Omit<IBooking, 'id'> & { id: null };
