import dayjs from 'dayjs/esm';

import { IAnandKarajBooking } from 'app/entities/anand-karaj-booking/anand-karaj-booking.model';
import { IBooking } from 'app/entities/booking/booking.model';
import { VolunteerStatus } from 'app/entities/enumerations/volunteer-status.model';

export interface IVolunteerDuty {
  id: number;
  dutyDate?: dayjs.Dayjs | null;
  startTime?: dayjs.Dayjs | null;
  endTime?: dayjs.Dayjs | null;
  volunteerName?: string | null;
  phone?: string | null;
  email?: string | null;
  dutyName?: string | null;
  dutyArea?: string | null;
  status?: keyof typeof VolunteerStatus | null;
  notes?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  booking?: Pick<IBooking, 'id' | 'referenceNo'> | null;
  anandKarajBooking?: Pick<IAnandKarajBooking, 'id' | 'referenceNo'> | null;
}

export type NewVolunteerDuty = Omit<IVolunteerDuty, 'id'> & { id: null };
