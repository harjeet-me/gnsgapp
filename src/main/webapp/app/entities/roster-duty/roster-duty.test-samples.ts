import dayjs from 'dayjs/esm';

import { IRosterDuty, NewRosterDuty } from './roster-duty.model';

export const sampleWithRequiredData: IRosterDuty = {
  id: 28986,
  dutyDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T10:38'),
  endTime: dayjs('2026-05-15T17:16'),
  dutyName: 'simple pish',
  status: 'COMPLETED',
};

export const sampleWithPartialData: IRosterDuty = {
  id: 764,
  dutyDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T11:42'),
  endTime: dayjs('2026-05-15T15:08'),
  dutyName: 'furthermore amid yowza',
  locationText: 'ew male',
  status: 'DRAFT',
  declineReason: 'aw',
  paymentEligible: true,
  notes: '../fake-data/blob/hipster.txt',
  completionNotes: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T22:49'),
};

export const sampleWithFullData: IRosterDuty = {
  id: 17324,
  dutyDate: dayjs('2026-05-16'),
  startTime: dayjs('2026-05-15T09:10'),
  endTime: dayjs('2026-05-15T11:42'),
  dutyName: 'that',
  dutyCategory: 'AKHAND_PATH',
  locationText: 'scientific',
  status: 'CANCELLED',
  attendanceStatus: 'PRESENT',
  assignedAt: dayjs('2026-05-15T06:42'),
  respondedAt: dayjs('2026-05-16T03:15'),
  declineReason: 'atop mid',
  rateAmount: 12974.48,
  calculatedAmount: 11452.33,
  paymentEligible: true,
  paymentGenerated: false,
  notes: '../fake-data/blob/hipster.txt',
  completionNotes: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T06:09'),
  createdBy: 'idolized skateboard mechanically',
  lastModifiedDate: dayjs('2026-05-15T11:26'),
  lastModifiedBy: 'sternly',
  archived: true,
};

export const sampleWithNewData: NewRosterDuty = {
  dutyDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T23:34'),
  endTime: dayjs('2026-05-16T05:20'),
  dutyName: 'hole yahoo ouch',
  status: 'DRAFT',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
