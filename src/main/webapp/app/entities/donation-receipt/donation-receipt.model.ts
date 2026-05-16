import dayjs from 'dayjs/esm';

import { DonationReceiptStatus } from 'app/entities/enumerations/donation-receipt-status.model';

export interface IDonationReceipt {
  id: number;
  receiptNo?: string | null;
  donorName?: string | null;
  donorPhone?: string | null;
  donorEmail?: string | null;
  donorAddress?: string | null;
  donationDate?: dayjs.Dayjs | null;
  amount?: number | null;
  donationCategory?: string | null;
  paymentMethod?: string | null;
  referenceType?: string | null;
  referenceNo?: string | null;
  status?: keyof typeof DonationReceiptStatus | null;
  receiptText?: string | null;
  emailedAt?: dayjs.Dayjs | null;
  issuedBy?: string | null;
  notes?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
}

export type NewDonationReceipt = Omit<IDonationReceipt, 'id'> & { id: null };
