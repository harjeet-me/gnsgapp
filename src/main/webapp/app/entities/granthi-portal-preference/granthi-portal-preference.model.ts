import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';

export interface IGranthiPortalPreference {
  id: number;
  loginEmail?: string | null;
  allowEmailNotification?: boolean | null;
  allowSmsNotification?: boolean | null;
  allowWhatsappNotification?: boolean | null;
  showUpcomingPayments?: boolean | null;
  notes?: string | null;
  granthi?: Pick<IGranthiSingh, 'id' | 'fullName'> | null;
}

export type NewGranthiPortalPreference = Omit<IGranthiPortalPreference, 'id'> & { id: null };
