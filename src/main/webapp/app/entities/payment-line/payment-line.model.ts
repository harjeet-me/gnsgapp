import dayjs from 'dayjs/esm';

import { PaymentLineType } from 'app/entities/enumerations/payment-line-type.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { IPaymentBatch } from 'app/entities/payment-batch/payment-batch.model';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';

export interface IPaymentLine {
  id: number;
  lineType?: keyof typeof PaymentLineType | null;
  lineDate?: dayjs.Dayjs | null;
  description?: string | null;
  quantity?: number | null;
  rate?: number | null;
  amount?: number | null;
  taxAmount?: number | null;
  netAmount?: number | null;
  visibleToGranthi?: boolean | null;
  notes?: string | null;
  paymentBatch?: Pick<IPaymentBatch, 'id' | 'batchNo'> | null;
  granthi?: Pick<IGranthiSingh, 'id' | 'fullName'> | null;
  rosterDuty?: Pick<IRosterDuty, 'id'> | null;
}

export type NewPaymentLine = Omit<IPaymentLine, 'id'> & { id: null };
