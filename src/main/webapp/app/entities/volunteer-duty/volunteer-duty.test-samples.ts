import dayjs from 'dayjs/esm';

import { IVolunteerDuty, NewVolunteerDuty } from './volunteer-duty.model';

export const sampleWithRequiredData: IVolunteerDuty = {
  id: 26072,
  dutyDate: dayjs('2026-05-15'),
  volunteerName: 'hmph including',
  dutyName: 'maul',
  status: 'ABSENT',
};

export const sampleWithPartialData: IVolunteerDuty = {
  id: 18195,
  dutyDate: dayjs('2026-05-16'),
  startTime: dayjs('2026-05-16T03:06'),
  endTime: dayjs('2026-05-16T02:04'),
  volunteerName: 'woot',
  dutyName: 'capsize',
  status: 'CANCELLED',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IVolunteerDuty = {
  id: 7913,
  dutyDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T15:31'),
  endTime: dayjs('2026-05-15T17:20'),
  volunteerName: 'ack',
  phone: '353-294-6218 x0207',
  email: 'Eric.Bergstrom@hotmail.com',
  dutyName: 'astride',
  dutyArea: 'famously round',
  status: 'ASSIGNED',
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-16T01:23'),
  createdBy: 'pfft insist gosh',
};

export const sampleWithNewData: NewVolunteerDuty = {
  dutyDate: dayjs('2026-05-15'),
  volunteerName: 'zealous',
  dutyName: 'scrutinise through',
  status: 'CONFIRMED',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
