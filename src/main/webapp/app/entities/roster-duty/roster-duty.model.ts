import dayjs from 'dayjs/esm';

import { IAnandKarajBooking } from 'app/entities/anand-karaj-booking/anand-karaj-booking.model';
import { IBooking } from 'app/entities/booking/booking.model';
import { AttendanceStatus } from 'app/entities/enumerations/attendance-status.model';
import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { DutyStatus } from 'app/entities/enumerations/duty-status.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';

export interface IRosterDuty {
  id: number;
  dutyDate?: dayjs.Dayjs | null;
  startTime?: dayjs.Dayjs | null;
  endTime?: dayjs.Dayjs | null;
  dutyName?: string | null;
  dutyCategory?: keyof typeof BookingCategory | null;
  locationText?: string | null;
  status?: keyof typeof DutyStatus | null;
  attendanceStatus?: keyof typeof AttendanceStatus | null;
  assignedAt?: dayjs.Dayjs | null;
  respondedAt?: dayjs.Dayjs | null;
  declineReason?: string | null;
  rateAmount?: number | null;
  calculatedAmount?: number | null;
  paymentEligible?: boolean | null;
  paymentGenerated?: boolean | null;
  notes?: string | null;
  completionNotes?: string | null;
  extraData?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  lastModifiedBy?: string | null;
  archived?: boolean | null;
  assignedGranthi?: Pick<IGranthiSingh, 'id' | 'fullName'> | null;
  booking?: Pick<IBooking, 'id' | 'referenceNo'> | null;
  anandKarajBooking?: Pick<IAnandKarajBooking, 'id' | 'referenceNo'> | null;
}

export type NewRosterDuty = Omit<IRosterDuty, 'id'> & { id: null };
