import dayjs from 'dayjs/esm';

import { CalendarViewType } from 'app/entities/enumerations/calendar-view-type.model';

export interface ICalendarViewSetting {
  id: number;
  viewName?: string | null;
  viewType?: keyof typeof CalendarViewType | null;
  isDefault?: boolean | null;
  showProgramBookings?: boolean | null;
  showAnandKarajBookings?: boolean | null;
  showRosterDuties?: boolean | null;
  showVolunteerDuties?: boolean | null;
  showPalkiDispatch?: boolean | null;
  showCancelledEvents?: boolean | null;
  defaultStartHour?: number | null;
  defaultEndHour?: number | null;
  slotDurationMinutes?: number | null;
  colorProgramBooking?: string | null;
  colorAnandKaraj?: string | null;
  colorRosterDuty?: string | null;
  colorVolunteerDuty?: string | null;
  colorPalkiDispatch?: string | null;
  createdBy?: string | null;
  createdDate?: dayjs.Dayjs | null;
}

export type NewCalendarViewSetting = Omit<ICalendarViewSetting, 'id'> & { id: null };
