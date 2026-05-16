import dayjs from 'dayjs/esm';

import { AttendanceStatus } from 'app/entities/enumerations/attendance-status.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';

export interface IDutyAttendance {
  id: number;
  attendanceDate?: dayjs.Dayjs | null;
  checkInTime?: dayjs.Dayjs | null;
  checkOutTime?: dayjs.Dayjs | null;
  status?: keyof typeof AttendanceStatus | null;
  markedBy?: string | null;
  gpsLocation?: string | null;
  notes?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  rosterDuty?: Pick<IRosterDuty, 'id'> | null;
  granthi?: Pick<IGranthiSingh, 'id' | 'fullName'> | null;
}

export type NewDutyAttendance = Omit<IDutyAttendance, 'id'> & { id: null };
