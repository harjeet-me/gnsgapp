import dayjs from 'dayjs/esm';

import { IPaymentBatch, NewPaymentBatch } from './payment-batch.model';

export const sampleWithRequiredData: IPaymentBatch = {
  id: 30584,
  batchNo: 'dimly',
  periodStartDate: dayjs('2026-05-15'),
  periodEndDate: dayjs('2026-05-15'),
  status: 'DRAFT',
};

export const sampleWithPartialData: IPaymentBatch = {
  id: 28304,
  batchNo: 'from so',
  periodStartDate: dayjs('2026-05-16'),
  periodEndDate: dayjs('2026-05-15'),
  totalDuties: 9482,
  status: 'UPCOMING',
  approvedBy: 'impeccable frizz wherever',
  approvedDate: dayjs('2026-05-15T13:19'),
  paidDate: dayjs('2026-05-15T17:49'),
  paymentMethod: 'phew',
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T12:04'),
  lastModifiedDate: dayjs('2026-05-15T23:29'),
  lastModifiedBy: 'via however omelet',
  archived: true,
};

export const sampleWithFullData: IPaymentBatch = {
  id: 17475,
  batchNo: 'now ew',
  periodStartDate: dayjs('2026-05-15'),
  periodEndDate: dayjs('2026-05-15'),
  totalLines: 1560,
  totalDuties: 7371,
  totalAmount: 19715.75,
  status: 'APPROVED',
  approvedBy: 'glimmer while primary',
  approvedDate: dayjs('2026-05-15T10:00'),
  paidDate: dayjs('2026-05-15T22:51'),
  paymentMethod: 'underneath rusty',
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T10:37'),
  createdBy: 'voluminous',
  lastModifiedDate: dayjs('2026-05-15T11:18'),
  lastModifiedBy: 'meh',
  archived: false,
};

export const sampleWithNewData: NewPaymentBatch = {
  batchNo: 'perfection epic make',
  periodStartDate: dayjs('2026-05-15'),
  periodEndDate: dayjs('2026-05-15'),
  status: 'CANCELLED',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
