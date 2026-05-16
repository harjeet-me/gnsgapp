import dayjs from 'dayjs/esm';

export interface IAuditEvent {
  id: number;
  entityName?: string | null;
  entityId?: string | null;
  action?: string | null;
  oldValue?: string | null;
  newValue?: string | null;
  changedBy?: string | null;
  changedAt?: dayjs.Dayjs | null;
  ipAddress?: string | null;
  userAgent?: string | null;
}

export type NewAuditEvent = Omit<IAuditEvent, 'id'> & { id: null };
