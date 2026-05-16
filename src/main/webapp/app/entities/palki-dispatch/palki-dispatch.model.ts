import dayjs from 'dayjs/esm';

import { IBooking } from 'app/entities/booking/booking.model';
import { PalkiDispatchStatus } from 'app/entities/enumerations/palki-dispatch-status.model';

export interface IPalkiDispatch {
  id: number;
  dispatchNo?: string | null;
  dispatchDate?: dayjs.Dayjs | null;
  pickupTime?: dayjs.Dayjs | null;
  returnTime?: dayjs.Dayjs | null;
  status?: keyof typeof PalkiDispatchStatus | null;
  requesterName?: string | null;
  phone?: string | null;
  address?: string | null;
  transportType?: string | null;
  vehicleNo?: string | null;
  driverName?: string | null;
  driverPhone?: string | null;
  dispatchedBy?: string | null;
  receivedBy?: string | null;
  returnedReceivedBy?: string | null;
  rumaleCount?: number | null;
  palkiItems?: string | null;
  dispatchCondition?: string | null;
  returnCondition?: string | null;
  securityDeposit?: number | null;
  damageCharge?: number | null;
  notes?: string | null;
  extraData?: string | null;
  createdDate?: dayjs.Dayjs | null;
  createdBy?: string | null;
  booking?: Pick<IBooking, 'id' | 'referenceNo'> | null;
}

export type NewPalkiDispatch = Omit<IPalkiDispatch, 'id'> & { id: null };
