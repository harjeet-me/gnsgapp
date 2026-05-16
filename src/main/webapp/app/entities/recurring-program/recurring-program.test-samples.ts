import dayjs from 'dayjs/esm';

import { IRecurringProgram, NewRecurringProgram } from './recurring-program.model';

export const sampleWithRequiredData: IRecurringProgram = {
  id: 23023,
  name: 'even unimportant kookily',
  category: 'FUNERAL',
  frequency: 'CUSTOM',
  startDate: dayjs('2026-05-15'),
};

export const sampleWithPartialData: IRecurringProgram = {
  id: 17151,
  name: 'leading ha towards',
  category: 'SEHAJ_PATH',
  frequency: 'CUSTOM',
  startDate: dayjs('2026-05-15'),
  endDate: dayjs('2026-05-15'),
  locationText: 'huzzah crossly microchip',
};

export const sampleWithFullData: IRecurringProgram = {
  id: 9031,
  name: 'underneath ample',
  category: 'SEHAJ_PATH_BHOG',
  frequency: 'YEARLY',
  startDate: dayjs('2026-05-16'),
  endDate: dayjs('2026-05-15'),
  startTime: 'an bah metabolise',
  endTime: 'freely hopelessly go',
  locationText: 'tattered politely',
  autoCreateBooking: true,
  nextRunDate: dayjs('2026-05-16'),
  active: true,
  notes: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T06:05'),
  createdBy: 'sleepily',
};

export const sampleWithNewData: NewRecurringProgram = {
  name: 'even failing upward',
  category: 'SUKHMANI_SAHIB',
  frequency: 'WEEKLY',
  startDate: dayjs('2026-05-15'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
