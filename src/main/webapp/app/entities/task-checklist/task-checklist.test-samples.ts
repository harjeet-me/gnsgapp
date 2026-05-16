import dayjs from 'dayjs/esm';

import { ITaskChecklist, NewTaskChecklist } from './task-checklist.model';

export const sampleWithRequiredData: ITaskChecklist = {
  id: 8708,
  taskName: 'faraway gracefully solder',
  status: 'PENDING',
};

export const sampleWithPartialData: ITaskChecklist = {
  id: 32485,
  referenceType: 'when gadzooks pfft',
  referenceNo: 'overvalue tabulate',
  taskName: 'affectionate',
  dueDate: dayjs('2026-05-15'),
  assignedTo: 'following',
  status: 'CANCELLED',
  completedAt: dayjs('2026-05-16T03:38'),
};

export const sampleWithFullData: ITaskChecklist = {
  id: 20222,
  referenceType: 'soup',
  referenceNo: 'trim carelessly pace',
  taskName: 'scamper eek',
  taskCategory: 'tough',
  dueDate: dayjs('2026-05-15'),
  dueTime: 'apud phew',
  assignedTo: 'consequently awareness puppet',
  status: 'PENDING',
  completedAt: dayjs('2026-05-15T20:30'),
  completedBy: 'worldly',
  notes: '../fake-data/blob/hipster.txt',
  createdDate: dayjs('2026-05-15T12:04'),
  createdBy: 'madly gadzooks gladly',
};

export const sampleWithNewData: NewTaskChecklist = {
  taskName: 'toward communicate ack',
  status: 'PENDING',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
