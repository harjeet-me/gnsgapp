import dayjs from 'dayjs/esm';

import { IAnandKarajBooking, NewAnandKarajBooking } from './anand-karaj-booking.model';

export const sampleWithRequiredData: IAnandKarajBooking = {
  id: 27062,
  referenceNo: 'fond gadzooks',
  title: 'towards whose joy',
  anandKarajDate: dayjs('2026-05-16'),
  startTime: dayjs('2026-05-15T16:55'),
  endTime: dayjs('2026-05-15T13:48'),
  status: 'COMPLETED',
  groomName: 'pish zowie accidentally',
  brideName: 'furthermore gifted',
};

export const sampleWithPartialData: IAnandKarajBooking = {
  id: 1023,
  referenceNo: 'lovingly',
  title: 'solvency gloat',
  anandKarajDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-16T00:00'),
  endTime: dayjs('2026-05-16T03:32'),
  durationMinutes: 6289,
  status: 'PENDING',
  email: 'Robert.Mohr@gmail.com',
  groomName: 'from print',
  groomMotherName: 'astride feather',
  groomAddress: '../fake-data/blob/hipster.txt',
  brideName: 'shark',
  brideFatherName: 'immediately',
  brideMotherName: 'crumble uncork aha',
  receiptNo: 'dereference',
  sourceChannel: 'eyeglasses but made-up',
  confirmationText: '../fake-data/blob/hipster.txt',
  lastModifiedBy: 'tame',
  archived: false,
};

export const sampleWithFullData: IAnandKarajBooking = {
  id: 6130,
  referenceNo: 'consequently within',
  externalRefNo: 'apropos yahoo yet',
  title: 'concerned vainly',
  anandKarajDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T17:32'),
  endTime: dayjs('2026-05-15T21:27'),
  durationMinutes: 8828,
  status: 'COMPLETED',
  contactPerson: 'ick scented',
  phone: '705-777-4563 x569',
  email: 'Bridie16@gmail.com',
  locationText: 'abaft encouragement traduce',
  address: '../fake-data/blob/hipster.txt',
  groomName: 'ack nutritious until',
  groomFatherName: 'whoa how',
  groomMotherName: 'belabor what bowler',
  groomAddress: '../fake-data/blob/hipster.txt',
  brideName: 'well-lit indeed',
  brideFatherName: 'knowingly sell over',
  brideMotherName: 'ah',
  brideAddress: '../fake-data/blob/hipster.txt',
  amount: 15459.46,
  depositPaid: 30650.75,
  balanceDue: 11563.81,
  paymentStatus: 'elegantly',
  receiptNo: 'nor geez gracefully',
  sourceChannel: 'yet doting cop-out',
  specialInstructions: '../fake-data/blob/hipster.txt',
  internalNotes: '../fake-data/blob/hipster.txt',
  confirmationText: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-16T04:40'),
  createdBy: 'marathon import sick',
  lastModifiedDate: dayjs('2026-05-15T09:03'),
  lastModifiedBy: 'afore',
  archived: true,
};

export const sampleWithNewData: NewAnandKarajBooking = {
  referenceNo: 'whenever',
  title: 'furlough',
  anandKarajDate: dayjs('2026-05-15'),
  startTime: dayjs('2026-05-15T16:49'),
  endTime: dayjs('2026-05-15T17:55'),
  status: 'DRAFT',
  groomName: 'cautious digital because',
  brideName: 'knavishly shallow reprove',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
