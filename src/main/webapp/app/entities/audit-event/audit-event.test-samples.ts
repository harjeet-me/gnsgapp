import dayjs from 'dayjs/esm';

import { IAuditEvent, NewAuditEvent } from './audit-event.model';

export const sampleWithRequiredData: IAuditEvent = {
  id: 10215,
  entityName: 'past boohoo',
  action: 'reiterate',
};

export const sampleWithPartialData: IAuditEvent = {
  id: 7632,
  entityName: 'strictly who',
  entityId: 'outdo inasmuch',
  action: 'grubby',
  oldValue: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IAuditEvent = {
  id: 24037,
  entityName: 'upright taxicab',
  entityId: 'on',
  action: 'indeed',
  oldValue: '../fake-data/blob/hipster.txt',
  newValue: '../fake-data/blob/hipster.txt',
  changedBy: 'gee awful',
  changedAt: dayjs('2026-05-15T19:00'),
  ipAddress: 'delight prohibition',
  userAgent: 'haul phooey',
};

export const sampleWithNewData: NewAuditEvent = {
  entityName: 'yuck',
  action: 'whitewash sand',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
