import dayjs from 'dayjs/esm';

import { IGranthiSingh, NewGranthiSingh } from './granthi-singh.model';

export const sampleWithRequiredData: IGranthiSingh = {
  id: 19462,
  granthiType: 'RAGI',
  fullName: 'owlishly pleased',
  status: 'ACTIVE',
};

export const sampleWithPartialData: IGranthiSingh = {
  id: 30968,
  granthiType: 'OTHER',
  fullName: 'past during because',
  displayName: 'around taxicab reckless',
  email: 'Sean_Smith@gmail.com',
  address: '../fake-data/blob/hipster.txt',
  notes: '../fake-data/blob/hipster.txt',
  status: 'INACTIVE',
  createdDate: dayjs('2026-05-16T03:37'),
  createdBy: 'victoriously',
};

export const sampleWithFullData: IGranthiSingh = {
  id: 547,
  granthiType: 'OFFICE_STAFF',
  employeeNo: 'toady',
  fullName: 'beneath partially',
  displayName: 'fatally if',
  phone: '305-812-8248 x73635',
  email: 'Corey70@gmail.com',
  emergencyContactName: 'unto stage',
  emergencyContactPhone: 'pish how gah',
  address: '../fake-data/blob/hipster.txt',
  skills: '../fake-data/blob/hipster.txt',
  defaultHourlyRate: 11060.53,
  defaultProgramRate: 4333.92,
  paymentMethod: 'before accept',
  bankOrPaymentNote: 'until supposing',
  notes: '../fake-data/blob/hipster.txt',
  status: 'INACTIVE',
  createdDate: dayjs('2026-05-16T02:02'),
  createdBy: 'knuckle',
  lastModifiedDate: dayjs('2026-05-16T04:04'),
  lastModifiedBy: 'limply tune-up iridescence',
};

export const sampleWithNewData: NewGranthiSingh = {
  granthiType: 'VOLUNTEER',
  fullName: 'because via until',
  status: 'INACTIVE',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
