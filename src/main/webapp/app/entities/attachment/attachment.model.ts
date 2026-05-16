import dayjs from 'dayjs/esm';

export interface IAttachment {
  id: number;
  fileName?: string | null;
  fileType?: string | null;
  fileUrl?: string | null;
  fileSize?: number | null;
  referenceType?: string | null;
  referenceNo?: string | null;
  uploadedAt?: dayjs.Dayjs | null;
  uploadedBy?: string | null;
  notes?: string | null;
}

export type NewAttachment = Omit<IAttachment, 'id'> & { id: null };
