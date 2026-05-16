import dayjs from 'dayjs/esm';

import { ExportFormat } from 'app/entities/enumerations/export-format.model';
import { ReportType } from 'app/entities/enumerations/report-type.model';

export interface IReportSnapshot {
  id: number;
  reportType?: keyof typeof ReportType | null;
  reportName?: string | null;
  periodStartDate?: dayjs.Dayjs | null;
  periodEndDate?: dayjs.Dayjs | null;
  generatedFor?: string | null;
  exportFormat?: keyof typeof ExportFormat | null;
  totalBookings?: number | null;
  totalDuties?: number | null;
  totalCompletedDuties?: number | null;
  totalDeclinedDuties?: number | null;
  totalAbsentDuties?: number | null;
  totalPaymentAmount?: number | null;
  generatedAt?: dayjs.Dayjs | null;
  generatedBy?: string | null;
  reportData?: string | null;
  notes?: string | null;
}

export type NewReportSnapshot = Omit<IReportSnapshot, 'id'> & { id: null };
