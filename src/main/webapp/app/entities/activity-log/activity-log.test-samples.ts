import dayjs from 'dayjs/esm';

import { IActivityLog, NewActivityLog } from './activity-log.model';

export const sampleWithRequiredData: IActivityLog = {
  id: 3150,
  activityType: 'qua',
};

export const sampleWithPartialData: IActivityLog = {
  id: 27415,
  referenceType: 'for begonia outflank',
  referenceNo: 'around scar',
  activityType: 'mythology qua quickly',
  description: '../fake-data/blob/hipster.txt',
  performedBy: 'status',
};

export const sampleWithFullData: IActivityLog = {
  id: 30848,
  referenceType: 'director',
  referenceNo: 'gadzooks submissive',
  activityType: 'yippee than',
  description: '../fake-data/blob/hipster.txt',
  performedBy: 'hold',
  performedAt: dayjs('2026-05-15T20:05'),
  createdDate: dayjs('2026-05-15T07:36'),
};

export const sampleWithNewData: NewActivityLog = {
  activityType: 'where left',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
