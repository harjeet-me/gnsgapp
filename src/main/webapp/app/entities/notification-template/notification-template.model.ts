import dayjs from 'dayjs/esm';

export interface INotificationTemplate {
  id: number;
  templateCode?: string | null;
  templateName?: string | null;
  channel?: string | null;
  subjectTemplate?: string | null;
  bodyTemplate?: string | null;
  language?: string | null;
  active?: boolean | null;
  notes?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewNotificationTemplate = Omit<INotificationTemplate, 'id'> & { id: null };
