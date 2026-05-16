import dayjs from 'dayjs/esm';

import { AnnouncementStatus } from 'app/entities/enumerations/announcement-status.model';

export interface IAnnouncement {
  id: number;
  title?: string | null;
  language?: string | null;
  announcementDate?: dayjs.Dayjs | null;
  publishAt?: dayjs.Dayjs | null;
  expireAt?: dayjs.Dayjs | null;
  channel?: string | null;
  status?: keyof typeof AnnouncementStatus | null;
  message?: string | null;
  referenceType?: string | null;
  referenceNo?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewAnnouncement = Omit<IAnnouncement, 'id'> & { id: null };
