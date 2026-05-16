import dayjs from 'dayjs/esm';

import { IProgramListReport, NewProgramListReport } from './program-list-report.model';

export const sampleWithRequiredData: IProgramListReport = {
  id: 13725,
  reportName: 'CD gently',
  reportType: 'PAYMENT_SUMMARY',
  periodStartDate: dayjs('2026-05-16'),
  periodEndDate: dayjs('2026-05-16'),
};

export const sampleWithPartialData: IProgramListReport = {
  id: 12835,
  reportName: 'apostrophize below beret',
  reportType: 'GRANTHI_PERFORMANCE',
  periodStartDate: dayjs('2026-05-16'),
  periodEndDate: dayjs('2026-05-15'),
  generatedBy: 'cellar father unimpressively',
  exportFormat: 'EXCEL',
  totalAnandKaraj: 29382,
  totalFuneral: 30891,
  totalSehajPath: 28545,
  includedCategories: 'broadly',
  includedLocations: 'singing porter amongst',
  printableText: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IProgramListReport = {
  id: 20578,
  reportName: 'mobilize vast',
  reportType: 'DAILY_PROGRAM_LIST',
  periodStartDate: dayjs('2026-05-16'),
  periodEndDate: dayjs('2026-05-16'),
  generatedAt: dayjs('2026-05-15T07:59'),
  generatedBy: 'apud indeed equally',
  exportFormat: 'PDF',
  totalPrograms: 9504,
  totalAnandKaraj: 27253,
  totalFuneral: 29933,
  totalAkhandPath: 17274,
  totalSehajPath: 2026,
  includedCategories: 'the',
  includedLocations: 'polished polite measly',
  includedGranthis: 'print',
  printableText: '../fake-data/blob/hipster.txt',
  reportData: '../fake-data/blob/hipster.txt',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewProgramListReport = {
  reportName: 'nicely',
  reportType: 'WEEKLY_PROGRAMS',
  periodStartDate: dayjs('2026-05-16'),
  periodEndDate: dayjs('2026-05-15'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
