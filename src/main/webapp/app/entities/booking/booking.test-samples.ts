import dayjs from 'dayjs/esm';

import { IBooking, NewBooking } from './booking.model';

export const sampleWithRequiredData: IBooking = {
  id: 4955,
  referenceNo: 'annually',
  category: 'KATHA',
  title: 'esteemed glimmer',
  requesterName: 'before oh splosh',
  bookingDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-16T01:58'),
  endTime: dayjs('2026-05-15T21:32'),
  status: 'COMPLETED',
};

export const sampleWithPartialData: IBooking = {
  id: 15149,
  referenceNo: 'beside zowie',
  externalRefNo: 'because minus which',
  category: 'KATHA',
  title: 'which loftily however',
  requesterName: 'scared',
  phone: '283.773.4092',
  email: 'Pearl90@hotmail.com',
  bookingDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T15:00'),
  endTime: dayjs('2026-05-15T23:59'),
  durationMinutes: 25113,
  status: 'DRAFT',
  address: '../fake-data/blob/hipster.txt',
  depositPaid: 29888.86,
  balanceDue: 11470.71,
  paymentStatus: 'excess refer',
  receiptNo: 'sadly expensive however',
  sourceChannel: 'why because',
  confirmationText: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-16T05:32'),
  archived: true,
};

export const sampleWithFullData: IBooking = {
  id: 28482,
  referenceNo: 'pish despite',
  externalRefNo: 'justly',
  category: 'FUNERAL',
  title: 'purse trusty',
  requesterName: 'wherever courageously after',
  contactPerson: 'regarding vague',
  phone: '696.755.2012',
  email: 'Camylle_Heidenreich77@hotmail.com',
  bookingDate: dayjs('2026-05-16'),
  startTime: dayjs('2026-05-16T01:38'),
  endTime: dayjs('2026-05-15T21:07'),
  durationMinutes: 26461,
  status: 'CANCELLED',
  locationText: 'obnoxiously',
  address: '../fake-data/blob/hipster.txt',
  amount: 32518.5,
  depositPaid: 24282.69,
  balanceDue: 31135.28,
  paymentStatus: 'behind fiddle',
  receiptNo: 'brr aha guest',
  sourceChannel: 'chunder brr times',
  specialInstructions: '../fake-data/blob/hipster.txt',
  internalNotes: '../fake-data/blob/hipster.txt',
  confirmationText: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T06:17'),
  createdBy: 'petal thoughtfully ribbon',
  lastModifiedDate: dayjs('2026-05-15T21:35'),
  lastModifiedBy: 'scar',
  archived: true,
};

export const sampleWithNewData: NewBooking = {
  referenceNo: 'glossy',
  category: 'FUNERAL',
  title: 'nervously ah divert',
  requesterName: 'duh',
  bookingDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T20:29'),
  endTime: dayjs('2026-05-16T03:00'),
  status: 'PENDING',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
