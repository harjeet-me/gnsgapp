import dayjs from 'dayjs/esm';

import { BookingStatus } from 'app/entities/enumerations/booking-status.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { ILocation } from 'app/entities/location/location.model';

export interface IAnandKarajBooking {
  id: number;
  referenceNo?: string | null;
  externalRefNo?: string | null;
  title?: string | null;
  anandKarajDate?: dayjs.Dayjs | null;
  startTime?: dayjs.Dayjs | null;
  endTime?: dayjs.Dayjs | null;
  durationMinutes?: number | null;
  status?: keyof typeof BookingStatus | null;
  contactPerson?: string | null;
  phone?: string | null;
  email?: string | null;
  locationText?: string | null;
  address?: string | null;
  groomName?: string | null;
  groomFatherName?: string | null;
  groomMotherName?: string | null;
  groomAddress?: string | null;
  brideName?: string | null;
  brideFatherName?: string | null;
  brideMotherName?: string | null;
  brideAddress?: string | null;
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
  location?: Pick<ILocation, 'id' | 'name'> | null;
  assignedGranthi?: Pick<IGranthiSingh, 'id' | 'fullName'> | null;
}

export type NewAnandKarajBooking = Omit<IAnandKarajBooking, 'id'> & { id: null };
