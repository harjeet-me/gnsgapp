import dayjs from 'dayjs/esm';

import { TaskStatus } from 'app/entities/enumerations/task-status.model';

export interface ITaskChecklist {
  id: number;
  referenceType?: string | null;
  referenceNo?: string | null;
  taskName?: string | null;
  taskCategory?: string | null;
  dueDate?: dayjs.Dayjs | null;
  dueTime?: string | null;
  assignedTo?: string | null;
  status?: keyof typeof TaskStatus | null;
  completedAt?: dayjs.Dayjs | null;
  completedBy?: string | null;
  notes?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewTaskChecklist = Omit<ITaskChecklist, 'id'> & { id: null };
