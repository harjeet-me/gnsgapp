import dayjs from 'dayjs/esm';

export interface IMessageLog {
  id: number;
  referenceType?: string | null;
  referenceNo?: string | null;
  channel?: string | null;
  recipientName?: string | null;
  recipientAddress?: string | null;
  subject?: string | null;
  message?: string | null;
  status?: string | null;
  sentAt?: dayjs.Dayjs | null;
  errorMessage?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewMessageLog = Omit<IMessageLog, 'id'> & { id: null };
