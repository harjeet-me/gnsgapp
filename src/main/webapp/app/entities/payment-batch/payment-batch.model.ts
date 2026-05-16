import dayjs from 'dayjs/esm';

import { PaymentStatus } from 'app/entities/enumerations/payment-status.model';

export interface IPaymentBatch {
  id: number;
  batchNo?: string | null;
  periodStartDate?: dayjs.Dayjs | null;
  periodEndDate?: dayjs.Dayjs | null;
  totalLines?: number | null;
  totalDuties?: number | null;
  totalAmount?: number | null;
  status?: keyof typeof PaymentStatus | null;
  approvedBy?: string | null;
  approvedDate?: dayjs.Dayjs | null;
  paidDate?: dayjs.Dayjs | null;
  paymentMethod?: string | null;
  notes?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  lastModifiedBy?: string | null;
  archived?: boolean | null;
}

export type NewPaymentBatch = Omit<IPaymentBatch, 'id'> & { id: null };
