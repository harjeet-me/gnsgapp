import dayjs from 'dayjs/esm';

import { GranthiSinghType } from 'app/entities/enumerations/granthi-singh-type.model';
import { RecordStatus } from 'app/entities/enumerations/record-status.model';

export interface IGranthiSingh {
  id: number;
  granthiType?: keyof typeof GranthiSinghType | null;
  employeeNo?: string | null;
  fullName?: string | null;
  displayName?: string | null;
  phone?: string | null;
  email?: string | null;
  emergencyContactName?: string | null;
  emergencyContactPhone?: string | null;
  address?: string | null;
  skills?: string | null;
  defaultHourlyRate?: number | null;
  defaultProgramRate?: number | null;
  paymentMethod?: string | null;
  bankOrPaymentNote?: string | null;
  notes?: string | null;
  status?: keyof typeof RecordStatus | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  lastModifiedBy?: string | null;
}

export type NewGranthiSingh = Omit<IGranthiSingh, 'id'> & { id: null };
