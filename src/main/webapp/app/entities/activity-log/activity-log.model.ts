import dayjs from 'dayjs/esm';

export interface IActivityLog {
  id: number;
  referenceType?: string | null;
  referenceNo?: string | null;
  activityType?: string | null;
  description?: string | null;
  performedBy?: string | null;
  performedAt?: dayjs.Dayjs | null;
  createdDate?: dayjs.Dayjs | null;
}

export type NewActivityLog = Omit<IActivityLog, 'id'> & { id: null };
