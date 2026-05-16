import dayjs from 'dayjs/esm';

import { INotificationTemplate, NewNotificationTemplate } from './notification-template.model';

export const sampleWithRequiredData: INotificationTemplate = {
  id: 12221,
  templateCode: 'microchip red restaurant',
  templateName: 'tensely',
  channel: 'a scram',
  bodyTemplate: '../fake-data/blob/hipster.txt',
};

export const sampleWithPartialData: INotificationTemplate = {
  id: 31669,
  templateCode: 'heavenly among round',
  templateName: 'pfft quaintly baggy',
  channel: 'substantial recount kookily',
  subjectTemplate: 'woot',
  bodyTemplate: '../fake-data/blob/hipster.txt',
  active: false,
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T17:08'),
};

export const sampleWithFullData: INotificationTemplate = {
  id: 27418,
  templateCode: 'correctly how reasonable',
  templateName: 'instead tepid duh',
  channel: 'with',
  subjectTemplate: 'repentant',
  bodyTemplate: '../fake-data/blob/hipster.txt',
  language: 'definitive',
  active: false,
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-16T03:17'),
  createdBy: 'scientific neaten',
};

export const sampleWithNewData: NewNotificationTemplate = {
  templateCode: 'vague',
  templateName: 'tremendously',
  channel: 'worth who',
  bodyTemplate: '../fake-data/blob/hipster.txt',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
