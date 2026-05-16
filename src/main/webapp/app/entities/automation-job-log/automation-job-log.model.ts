import dayjs from 'dayjs/esm';

import { AutomationStatus } from 'app/entities/enumerations/automation-status.model';

export interface IAutomationJobLog {
  id: number;
  jobName?: string | null;
  jobType?: string | null;
  referenceType?: string | null;
  referenceNo?: string | null;
  status?: keyof typeof AutomationStatus | null;
  startedAt?: dayjs.Dayjs | null;
  finishedAt?: dayjs.Dayjs | null;
  recordsProcessed?: number | null;
  successCount?: number | null;
  failureCount?: number | null;
  errorMessage?: string | null;
  extraData?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewAutomationJobLog = Omit<IAutomationJobLog, 'id'> & { id: null };
