import dayjs from 'dayjs/esm';

import { IReportSnapshot, NewReportSnapshot } from './report-snapshot.model';

export const sampleWithRequiredData: IReportSnapshot = {
  id: 22191,
  reportType: 'PAYMENT_SUMMARY',
  reportName: 'delightfully',
};

export const sampleWithPartialData: IReportSnapshot = {
  id: 18219,
  reportType: 'MONTHLY_PROGRAM_LIST',
  reportName: 'rebuff like vastly',
  periodEndDate: dayjs('2026-05-15'),
  generatedFor: 'regarding aw',
  totalBookings: 19550,
  totalDuties: 23102,
  totalDeclinedDuties: 32215,
  generatedAt: dayjs('2026-05-15T16:00'),
  generatedBy: 'gigantic lounge gee',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IReportSnapshot = {
  id: 7276,
  reportType: 'GRANTHI_PERFORMANCE',
  reportName: 'boo lock barge',
  periodStartDate: dayjs('2026-05-15'),
  periodEndDate: dayjs('2026-05-15'),
  generatedFor: 'boohoo jealously lady',
  exportFormat: 'PRINT',
  totalBookings: 2807,
  totalDuties: 5445,
  totalCompletedDuties: 1249,
  totalDeclinedDuties: 5502,
  totalAbsentDuties: 27731,
  totalPaymentAmount: 2088.58,
  generatedAt: dayjs('2026-05-15T09:49'),
  generatedBy: 'bare approximate until',
  reportData: '../fake-data/blob/hipster.txt',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewReportSnapshot = {
  reportType: 'MONTHLY_PROGRAM_LIST',
  reportName: 'regarding',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
