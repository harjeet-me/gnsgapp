import dayjs from 'dayjs/esm';

import { IAnandKarajBooking } from 'app/entities/anand-karaj-booking/anand-karaj-booking.model';
import { IBooking } from 'app/entities/booking/booking.model';
import { CalendarEventType } from 'app/entities/enumerations/calendar-event-type.model';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';

export interface ICalendarEvent {
  id: number;
  eventType?: keyof typeof CalendarEventType | null;
  referenceType?: string | null;
  referenceNo?: string | null;
  title?: string | null;
  description?: string | null;
  startDateTime?: dayjs.Dayjs | null;
  endDateTime?: dayjs.Dayjs | null;
  allDay?: boolean | null;
  locationText?: string | null;
  status?: string | null;
  colorCode?: string | null;
  displayOrder?: number | null;
  isPrivate?: boolean | null;
  visibleToPublic?: boolean | null;
  visibleToGranthi?: boolean | null;
  extraData?: string | null;
  createdDate?: dayjs.Dayjs | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  booking?: Pick<IBooking, 'id' | 'referenceNo'> | null;
  anandKarajBooking?: Pick<IAnandKarajBooking, 'id' | 'referenceNo'> | null;
  rosterDuty?: Pick<IRosterDuty, 'id'> | null;
}

export type NewCalendarEvent = Omit<ICalendarEvent, 'id'> & { id: null };
