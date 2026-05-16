import dayjs from 'dayjs/esm';

import { IMessageLog, NewMessageLog } from './message-log.model';

export const sampleWithRequiredData: IMessageLog = {
  id: 27921,
  channel: 'justly profuse',
  status: 'gleefully',
};

export const sampleWithPartialData: IMessageLog = {
  id: 11116,
  referenceType: 'blowgun',
  channel: 'phooey',
  recipientName: 'ha',
  recipientAddress: 'meanwhile',
  status: 'though aw',
  createdBy: 'bookcase',
};

export const sampleWithFullData: IMessageLog = {
  id: 12541,
  referenceType: 'absent furthermore',
  referenceNo: 'till scary depute',
  channel: 'customise beloved lightly',
  recipientName: 'grouchy concerned although',
  recipientAddress: 'orchestrate relaunch',
  subject: 'drat',
  message: '../fake-data/blob/hipster.txt',
  status: 'gee except without',
  sentAt: dayjs('2026-05-15T11:39'),
  errorMessage: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T17:57'),
  createdBy: 'on diversity',
};

export const sampleWithNewData: NewMessageLog = {
  channel: 'underneath sup',
  status: 'wholly common circumnavigate',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
