import dayjs from 'dayjs/esm';

import { IPaymentLine, NewPaymentLine } from './payment-line.model';

export const sampleWithRequiredData: IPaymentLine = {
  id: 10764,
  lineType: 'PROGRAM',
  lineDate: dayjs('2026-05-15'),
  amount: 5375.65,
};

export const sampleWithPartialData: IPaymentLine = {
  id: 3058,
  lineType: 'OTHER',
  lineDate: dayjs('2026-05-16'),
  amount: 31323.56,
  taxAmount: 18157.42,
};

export const sampleWithFullData: IPaymentLine = {
  id: 10179,
  lineType: 'OTHER',
  lineDate: dayjs('2026-05-16'),
  description: 'oh accentuate lustrous',
  quantity: 5201.68,
  rate: 22219.68,
  amount: 3151.38,
  taxAmount: 15080.28,
  netAmount: 23376.01,
  visibleToGranthi: false,
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewPaymentLine = {
  lineType: 'DEDUCTION',
  lineDate: dayjs('2026-05-15'),
  amount: 5284.33,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
