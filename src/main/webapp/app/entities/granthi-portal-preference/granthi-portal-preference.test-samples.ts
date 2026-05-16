import { IGranthiPortalPreference, NewGranthiPortalPreference } from './granthi-portal-preference.model';

export const sampleWithRequiredData: IGranthiPortalPreference = {
  id: 27918,
};

export const sampleWithPartialData: IGranthiPortalPreference = {
  id: 3520,
  loginEmail: 'whose back absent',
  allowWhatsappNotification: false,
  showUpcomingPayments: false,
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IGranthiPortalPreference = {
  id: 28122,
  loginEmail: 'rapid offset sandy',
  allowEmailNotification: false,
  allowSmsNotification: false,
  allowWhatsappNotification: false,
  showUpcomingPayments: true,
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewGranthiPortalPreference = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
