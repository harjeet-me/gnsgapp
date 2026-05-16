import dayjs from 'dayjs/esm';

import { IDutyAttendance, NewDutyAttendance } from './duty-attendance.model';

export const sampleWithRequiredData: IDutyAttendance = {
  id: 16607,
  attendanceDate: dayjs('2026-05-15'),
  status: 'EXCUSED',
};

export const sampleWithPartialData: IDutyAttendance = {
  id: 7101,
  attendanceDate: dayjs('2026-05-16'),
  checkInTime: dayjs('2026-05-15T21:59'),
  checkOutTime: dayjs('2026-05-15T20:12'),
  status: 'PRESENT',
  gpsLocation: 'disarm blissfully',
  createdDate: dayjs('2026-05-15T15:25'),
};

export const sampleWithFullData: IDutyAttendance = {
  id: 10289,
  attendanceDate: dayjs('2026-05-15'),
  checkInTime: dayjs('2026-05-15T20:54'),
  checkOutTime: dayjs('2026-05-16T02:55'),
  status: 'PRESENT',
  markedBy: 'relaunch',
  gpsLocation: 'stealthily per',
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T22:39'),
  createdBy: 'minion psst despite',
};

export const sampleWithNewData: NewDutyAttendance = {
  attendanceDate: dayjs('2026-05-16'),
  status: 'ABSENT',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
