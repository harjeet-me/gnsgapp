import dayjs from 'dayjs/esm';

import { IAutomationJobLog, NewAutomationJobLog } from './automation-job-log.model';

export const sampleWithRequiredData: IAutomationJobLog = {
  id: 24691,
  jobName: 'for',
  status: 'CANCELLED',
};

export const sampleWithPartialData: IAutomationJobLog = {
  id: 184,
  jobName: 'psst neatly plait',
  jobType: 'sans vaguely',
  referenceType: 'ingratiate',
  referenceNo: 'yuck far-off under',
  status: 'SUCCESS',
  startedAt: dayjs('2026-05-16T04:30'),
  recordsProcessed: 24798,
  createdDate: dayjs('2026-05-15T19:18'),
  createdBy: 'likely brr',
};

export const sampleWithFullData: IAutomationJobLog = {
  id: 6808,
  jobName: 'insecure clonk supposing',
  jobType: 'pacemaker',
  referenceType: 'gee sell',
  referenceNo: 'frail the',
  status: 'SUCCESS',
  startedAt: dayjs('2026-05-15T10:09'),
  finishedAt: dayjs('2026-05-15T12:39'),
  recordsProcessed: 26614,
  successCount: 16528,
  failureCount: 6154,
  errorMessage: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T09:57'),
  createdBy: 'wonderfully cope',
};

export const sampleWithNewData: NewAutomationJobLog = {
  jobName: 'or',
  status: 'FAILED',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
