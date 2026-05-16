import dayjs from 'dayjs/esm';

import { ExportFormat } from 'app/entities/enumerations/export-format.model';
import { ReportType } from 'app/entities/enumerations/report-type.model';

export interface IProgramListReport {
  id: number;
  reportName?: string | null;
  reportType?: keyof typeof ReportType | null;
  periodStartDate?: dayjs.Dayjs | null;
  periodEndDate?: dayjs.Dayjs | null;
  generatedAt?: dayjs.Dayjs | null;
  generatedBy?: string | null;
  exportFormat?: keyof typeof ExportFormat | null;
  totalPrograms?: number | null;
  totalAnandKaraj?: number | null;
  totalFuneral?: number | null;
  totalAkhandPath?: number | null;
  totalSehajPath?: number | null;
  includedCategories?: string | null;
  includedLocations?: string | null;
  includedGranthis?: string | null;
  printableText?: string | null;
  reportData?: string | null;
  notes?: string | null;
}

export type NewProgramListReport = Omit<IProgramListReport, 'id'> & { id: null };
