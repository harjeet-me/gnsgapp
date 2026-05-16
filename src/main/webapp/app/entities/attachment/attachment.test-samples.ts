import dayjs from 'dayjs/esm';

import { IAttachment, NewAttachment } from './attachment.model';

export const sampleWithRequiredData: IAttachment = {
  id: 15526,
  fileName: 'ouch',
  fileUrl: 'until unruly',
};

export const sampleWithPartialData: IAttachment = {
  id: 25247,
  fileName: 'yellow fixed quickly',
  fileType: 'like lawful bah',
  fileUrl: 'drive anti worth',
  fileSize: 6079,
  referenceNo: 'vein',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IAttachment = {
  id: 21727,
  fileName: 'hierarchy ha editor',
  fileType: 'unless',
  fileUrl: 'outside long',
  fileSize: 25433,
  referenceType: 'athwart a',
  referenceNo: 'what woot',
  uploadedAt: dayjs('2026-05-15T14:27'),
  uploadedBy: 'lovingly once what',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewAttachment = {
  fileName: 'fatally responsibility',
  fileUrl: 'fully though deeply',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
