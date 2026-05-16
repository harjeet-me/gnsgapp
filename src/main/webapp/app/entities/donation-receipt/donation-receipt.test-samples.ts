import dayjs from 'dayjs/esm';

import { IDonationReceipt, NewDonationReceipt } from './donation-receipt.model';

export const sampleWithRequiredData: IDonationReceipt = {
  id: 24751,
  receiptNo: 'skateboard whisper',
  donorName: 'hole depart pliers',
  donationDate: dayjs('2026-05-16'),
  amount: 14832.23,
  status: 'DRAFT',
};

export const sampleWithPartialData: IDonationReceipt = {
  id: 26500,
  receiptNo: 'pinstripe hm',
  donorName: 'provided',
  donorEmail: 'vaguely help boohoo',
  donorAddress: '../fake-data/blob/hipster.txt',
  donationDate: dayjs('2026-05-15'),
  amount: 29993.68,
  paymentMethod: 'boo naughty babushka',
  status: 'DRAFT',
  emailedAt: dayjs('2026-05-15T15:07'),
};

export const sampleWithFullData: IDonationReceipt = {
  id: 32321,
  receiptNo: 'solidly',
  donorName: 'er hoot',
  donorPhone: 'ugh babushka nudge',
  donorEmail: 'serene',
  donorAddress: '../fake-data/blob/hipster.txt',
  donationDate: dayjs('2026-05-15'),
  amount: 26829.1,
  donationCategory: 'beret exasperation bookend',
  paymentMethod: 'likewise tensely',
  referenceType: 'forgo',
  referenceNo: 'advanced',
  status: 'ISSUED',
  receiptText: '../fake-data/blob/hipster.txt',
  emailedAt: dayjs('2026-05-15T07:26'),
  issuedBy: 'failing like',
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T20:38'),
  createdBy: 'carelessly minister',
};

export const sampleWithNewData: NewDonationReceipt = {
  receiptNo: 'jiggle shyly except',
  donorName: 'fatherly healthily',
  donationDate: dayjs('2026-05-15'),
  amount: 9006.3,
  status: 'EMAILED',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
