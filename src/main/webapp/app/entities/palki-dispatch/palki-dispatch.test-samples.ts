import dayjs from 'dayjs/esm';

import { IPalkiDispatch, NewPalkiDispatch } from './palki-dispatch.model';

export const sampleWithRequiredData: IPalkiDispatch = {
  id: 1378,
  dispatchNo: 'lava digitize',
  dispatchDate: dayjs('2026-05-15'),
  status: 'DELIVERED',
};

export const sampleWithPartialData: IPalkiDispatch = {
  id: 14062,
  dispatchNo: 'which',
  dispatchDate: dayjs('2026-05-16'),
  status: 'DELIVERED',
  transportType: 'underneath indeed fall',
  vehicleNo: 'fluctuate gastropod',
  returnedReceivedBy: 'retool forenenst',
  returnCondition: '../fake-data/blob/hipster.txt',
  securityDeposit: 13860.02,
  createdBy: 'accelerator better through',
};

export const sampleWithFullData: IPalkiDispatch = {
  id: 12428,
  dispatchNo: 'phew',
  dispatchDate: dayjs('2026-05-15'),
  pickupTime: dayjs('2026-05-15T07:59'),
  returnTime: dayjs('2026-05-15T21:52'),
  status: 'RETURNED',
  requesterName: 'debit supposing pressure',
  phone: '595-910-6326 x800',
  address: '../fake-data/blob/hipster.txt',
  transportType: 'apud',
  vehicleNo: 'gerbil suddenly vacantly',
  driverName: 'frenetically symbolise',
  driverPhone: 'innocently briskly swat',
  dispatchedBy: 'ill',
  receivedBy: 'loftily',
  returnedReceivedBy: 'zany',
  rumaleCount: 4807,
  palkiItems: '../fake-data/blob/hipster.txt',
  dispatchCondition: '../fake-data/blob/hipster.txt',
  returnCondition: '../fake-data/blob/hipster.txt',
  securityDeposit: 14496.13,
  damageCharge: 12691.15,
  notes: '../fake-data/blob/hipster.txt',
  extraData: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-16T04:39'),
  createdBy: 'fully',
};

export const sampleWithNewData: NewPalkiDispatch = {
  dispatchNo: 'utterly',
  dispatchDate: dayjs('2026-05-15'),
  status: 'RETURNED',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
