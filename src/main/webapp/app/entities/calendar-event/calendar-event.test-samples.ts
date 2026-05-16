import dayjs from 'dayjs/esm';

import { ICalendarEvent, NewCalendarEvent } from './calendar-event.model';

export const sampleWithRequiredData: ICalendarEvent = {
  id: 21029,
  eventType: 'RECURRING_PROGRAM',
  referenceType: 'overconfidently focused',
  referenceNo: 'consequently furthermore biodegradable',
  title: 'boo hm teeming',
  startDateTime: dayjs('2026-05-15T20:18'),
  endDateTime: dayjs('2026-05-15T09:48'),
};

export const sampleWithPartialData: ICalendarEvent = {
  id: 10336,
  eventType: 'VOLUNTEER_DUTY',
  referenceType: 'however',
  referenceNo: 'premium',
  title: 'bah imagineer',
  description: '../fake-data/blob/hipster.txt',
  startDateTime: dayjs('2026-05-15T18:04'),
  endDateTime: dayjs('2026-05-15T09:32'),
  allDay: true,
  locationText: 'char antagonize sand',
  status: 'gum inexperienced selfishly',
  visibleToGranthi: false,
  createdDate: dayjs('2026-05-15T20:11'),
  lastModifiedDate: dayjs('2026-05-16T02:21'),
};

export const sampleWithFullData: ICalendarEvent = {
  id: 3321,
  eventType: 'ROSTER_DUTY',
  referenceType: 'monasticism',
  referenceNo: 'goodwill',
  title: 'hmph',
  description: '../fake-data/blob/hipster.txt',
  startDateTime: dayjs('2026-05-15T15:25'),
  endDateTime: dayjs('2026-05-16T03:00'),
  allDay: false,
  locationText: 'yuck fooey',
  status: 'obedience gadzooks unique',
  colorCode: 'during wildly',
  displayOrder: 18345,
  isPrivate: false,
  visibleToPublic: true,
  visibleToGranthi: true,
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T22:56'),
  lastModifiedDate: dayjs('2026-05-16T02:31'),
};

export const sampleWithNewData: NewCalendarEvent = {
  eventType: 'PROGRAM_BOOKING',
  referenceType: 'signature whether cavernous',
  referenceNo: 'sauerkraut divert',
  title: 'when',
  startDateTime: dayjs('2026-05-15T17:37'),
  endDateTime: dayjs('2026-05-15T12:53'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
