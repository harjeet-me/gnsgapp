import dayjs from 'dayjs/esm';

import { UploadableMediaType } from 'app/entities/enumerations/uploadable-media-type.model';

export interface IMediaArchive {
  id: number;
  title?: string | null;
  uploadableMediaType?: keyof typeof UploadableMediaType | null;
  mediaDate?: dayjs.Dayjs | null;
  referenceType?: string | null;
  referenceNo?: string | null;
  fileUrl?: string | null;
  thumbnailUrl?: string | null;
  speakerOrJathaName?: string | null;
  description?: string | null;
  tags?: string | null;
  published?: boolean | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewMediaArchive = Omit<IMediaArchive, 'id'> & { id: null };
