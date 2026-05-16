import dayjs from 'dayjs/esm';

import { IAnnouncement, NewAnnouncement } from './announcement.model';

export const sampleWithRequiredData: IAnnouncement = {
  id: 14199,
  title: 'toward however swiftly',
  status: 'SCHEDULED',
  message: '../fake-data/blob/hipster.txt',
};

export const sampleWithPartialData: IAnnouncement = {
  id: 23747,
  title: 'boo scarification',
  language: 'injunction if',
  channel: 'unscramble pro',
  status: 'PUBLISHED',
  message: '../fake-data/blob/hipster.txt',
  referenceNo: 'ashamed righteously',
  createdBy: 'weird',
};

export const sampleWithFullData: IAnnouncement = {
  id: 4159,
  title: 'yippee',
  language: 'helplessly lest',
  announcementDate: dayjs('2026-05-15'),
  publishAt: dayjs('2026-05-15T18:59'),
  expireAt: dayjs('2026-05-16T02:32'),
  channel: 'thoroughly redesign pigsty',
  status: 'CANCELLED',
  message: '../fake-data/blob/hipster.txt',
  referenceType: 'midst',
  referenceNo: 'horde consequently circa',
  createdDate: dayjs('2026-05-16T03:21'),
  createdBy: 'where individual',
};

export const sampleWithNewData: NewAnnouncement = {
  title: 'immaculate yahoo',
  status: 'ARCHIVED',
  message: '../fake-data/blob/hipster.txt',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
