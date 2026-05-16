import dayjs from 'dayjs/esm';

import { IMediaArchive, NewMediaArchive } from './media-archive.model';

export const sampleWithRequiredData: IMediaArchive = {
  id: 25616,
  title: 'season bandwidth cafe',
  uploadableMediaType: 'DOCUMENT',
};

export const sampleWithPartialData: IMediaArchive = {
  id: 19887,
  title: 'covenant ha before',
  uploadableMediaType: 'DOCUMENT',
  referenceType: 'bleakly geez blah',
  thumbnailUrl: 'farmer limply',
  speakerOrJathaName: 'boo sneak or',
  description: '../fake-data/blob/hipster.txt',
  tags: 'pulp kissingly',
  createdBy: 'lest as',
};

export const sampleWithFullData: IMediaArchive = {
  id: 23594,
  title: 'before ack while',
  uploadableMediaType: 'DOCUMENT',
  mediaDate: dayjs('2026-05-15'),
  referenceType: 'jumbo since boastfully',
  referenceNo: 'embarrassment',
  fileUrl: 'past catch hmph',
  thumbnailUrl: 'boohoo if braid',
  speakerOrJathaName: 'forenenst supposing before',
  description: '../fake-data/blob/hipster.txt',
  tags: 'near solace however',
  published: true,
  createdDate: dayjs('2026-05-16T00:27'),
  createdBy: 'house ack though',
};

export const sampleWithNewData: NewMediaArchive = {
  title: 'round hawk',
  uploadableMediaType: 'OTHER',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
