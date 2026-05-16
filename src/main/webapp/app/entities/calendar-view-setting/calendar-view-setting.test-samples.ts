import dayjs from 'dayjs/esm';

import { ICalendarViewSetting, NewCalendarViewSetting } from './calendar-view-setting.model';

export const sampleWithRequiredData: ICalendarViewSetting = {
  id: 4285,
  viewName: 'during',
  viewType: 'DAY',
};

export const sampleWithPartialData: ICalendarViewSetting = {
  id: 14816,
  viewName: 'muffled sneaky',
  viewType: 'AGENDA',
  showProgramBookings: false,
  showVolunteerDuties: false,
  showCancelledEvents: true,
  slotDurationMinutes: 2251,
  colorVolunteerDuty: 'hype ferociously',
  createdDate: dayjs('2026-05-15T14:57'),
};

export const sampleWithFullData: ICalendarViewSetting = {
  id: 6612,
  viewName: 'fatally now',
  viewType: 'LIST',
  isDefault: false,
  showProgramBookings: true,
  showAnandKarajBookings: true,
  showRosterDuties: false,
  showVolunteerDuties: false,
  showPalkiDispatch: true,
  showCancelledEvents: false,
  defaultStartHour: 1,
  defaultEndHour: 6,
  slotDurationMinutes: 18991,
  colorProgramBooking: 'verbally disloyal formal',
  colorAnandKaraj: 'functional tabletop',
  colorRosterDuty: 'however yum athwart',
  colorVolunteerDuty: 'giving voluntarily towards',
  colorPalkiDispatch: 'provider from',
  createdBy: 'provided readies gleefully',
  createdDate: dayjs('2026-05-16T03:12'),
};

export const sampleWithNewData: NewCalendarViewSetting = {
  viewName: 'since scrape',
  viewType: 'AGENDA',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
