import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IPalkiDispatch, NewPalkiDispatch } from '../palki-dispatch.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPalkiDispatch for edit and NewPalkiDispatchFormGroupInput for create.
 */
type PalkiDispatchFormGroupInput = IPalkiDispatch | PartialWithRequiredKeyOf<NewPalkiDispatch>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPalkiDispatch | NewPalkiDispatch> = Omit<T, 'pickupTime' | 'returnTime' | 'createdDate'> & {
  pickupTime?: string | null;
  returnTime?: string | null;
  createdDate?: string | null;
};

type PalkiDispatchFormRawValue = FormValueOf<IPalkiDispatch>;

type NewPalkiDispatchFormRawValue = FormValueOf<NewPalkiDispatch>;

type PalkiDispatchFormDefaults = Pick<NewPalkiDispatch, 'id' | 'pickupTime' | 'returnTime' | 'createdDate'>;

type PalkiDispatchFormGroupContent = {
  id: FormControl<PalkiDispatchFormRawValue['id'] | NewPalkiDispatch['id']>;
  dispatchNo: FormControl<PalkiDispatchFormRawValue['dispatchNo']>;
  dispatchDate: FormControl<PalkiDispatchFormRawValue['dispatchDate']>;
  pickupTime: FormControl<PalkiDispatchFormRawValue['pickupTime']>;
  returnTime: FormControl<PalkiDispatchFormRawValue['returnTime']>;
  status: FormControl<PalkiDispatchFormRawValue['status']>;
  requesterName: FormControl<PalkiDispatchFormRawValue['requesterName']>;
  phone: FormControl<PalkiDispatchFormRawValue['phone']>;
  address: FormControl<PalkiDispatchFormRawValue['address']>;
  transportType: FormControl<PalkiDispatchFormRawValue['transportType']>;
  vehicleNo: FormControl<PalkiDispatchFormRawValue['vehicleNo']>;
  driverName: FormControl<PalkiDispatchFormRawValue['driverName']>;
  driverPhone: FormControl<PalkiDispatchFormRawValue['driverPhone']>;
  dispatchedBy: FormControl<PalkiDispatchFormRawValue['dispatchedBy']>;
  receivedBy: FormControl<PalkiDispatchFormRawValue['receivedBy']>;
  returnedReceivedBy: FormControl<PalkiDispatchFormRawValue['returnedReceivedBy']>;
  rumaleCount: FormControl<PalkiDispatchFormRawValue['rumaleCount']>;
  palkiItems: FormControl<PalkiDispatchFormRawValue['palkiItems']>;
  dispatchCondition: FormControl<PalkiDispatchFormRawValue['dispatchCondition']>;
  returnCondition: FormControl<PalkiDispatchFormRawValue['returnCondition']>;
  securityDeposit: FormControl<PalkiDispatchFormRawValue['securityDeposit']>;
  damageCharge: FormControl<PalkiDispatchFormRawValue['damageCharge']>;
  notes: FormControl<PalkiDispatchFormRawValue['notes']>;
  extraData: FormControl<PalkiDispatchFormRawValue['extraData']>;
  createdDate: FormControl<PalkiDispatchFormRawValue['createdDate']>;
  createdBy: FormControl<PalkiDispatchFormRawValue['createdBy']>;
  booking: FormControl<PalkiDispatchFormRawValue['booking']>;
};

export type PalkiDispatchFormGroup = FormGroup<PalkiDispatchFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PalkiDispatchFormService {
  createPalkiDispatchFormGroup(palkiDispatch?: PalkiDispatchFormGroupInput): PalkiDispatchFormGroup {
    const palkiDispatchRawValue = this.convertPalkiDispatchToPalkiDispatchRawValue({
      ...this.getFormDefaults(),
      ...(palkiDispatch ?? { id: null }),
    });
    return new FormGroup<PalkiDispatchFormGroupContent>({
      id: new FormControl(
        { value: palkiDispatchRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      dispatchNo: new FormControl(palkiDispatchRawValue.dispatchNo, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      dispatchDate: new FormControl(palkiDispatchRawValue.dispatchDate, {
        validators: [Validators.required],
      }),
      pickupTime: new FormControl(palkiDispatchRawValue.pickupTime),
      returnTime: new FormControl(palkiDispatchRawValue.returnTime),
      status: new FormControl(palkiDispatchRawValue.status, {
        validators: [Validators.required],
      }),
      requesterName: new FormControl(palkiDispatchRawValue.requesterName, {
        validators: [Validators.maxLength(150)],
      }),
      phone: new FormControl(palkiDispatchRawValue.phone, {
        validators: [Validators.maxLength(30)],
      }),
      address: new FormControl(palkiDispatchRawValue.address),
      transportType: new FormControl(palkiDispatchRawValue.transportType, {
        validators: [Validators.maxLength(80)],
      }),
      vehicleNo: new FormControl(palkiDispatchRawValue.vehicleNo, {
        validators: [Validators.maxLength(80)],
      }),
      driverName: new FormControl(palkiDispatchRawValue.driverName, {
        validators: [Validators.maxLength(150)],
      }),
      driverPhone: new FormControl(palkiDispatchRawValue.driverPhone, {
        validators: [Validators.maxLength(30)],
      }),
      dispatchedBy: new FormControl(palkiDispatchRawValue.dispatchedBy, {
        validators: [Validators.maxLength(100)],
      }),
      receivedBy: new FormControl(palkiDispatchRawValue.receivedBy, {
        validators: [Validators.maxLength(100)],
      }),
      returnedReceivedBy: new FormControl(palkiDispatchRawValue.returnedReceivedBy, {
        validators: [Validators.maxLength(100)],
      }),
      rumaleCount: new FormControl(palkiDispatchRawValue.rumaleCount, {
        validators: [Validators.min(0)],
      }),
      palkiItems: new FormControl(palkiDispatchRawValue.palkiItems),
      dispatchCondition: new FormControl(palkiDispatchRawValue.dispatchCondition),
      returnCondition: new FormControl(palkiDispatchRawValue.returnCondition),
      securityDeposit: new FormControl(palkiDispatchRawValue.securityDeposit, {
        validators: [Validators.min(0)],
      }),
      damageCharge: new FormControl(palkiDispatchRawValue.damageCharge, {
        validators: [Validators.min(0)],
      }),
      notes: new FormControl(palkiDispatchRawValue.notes),
      extraData: new FormControl(palkiDispatchRawValue.extraData),
      createdDate: new FormControl(palkiDispatchRawValue.createdDate),
      createdBy: new FormControl(palkiDispatchRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      booking: new FormControl(palkiDispatchRawValue.booking),
    });
  }

  getPalkiDispatch(form: PalkiDispatchFormGroup): IPalkiDispatch | NewPalkiDispatch {
    return this.convertPalkiDispatchRawValueToPalkiDispatch(form.getRawValue() as PalkiDispatchFormRawValue | NewPalkiDispatchFormRawValue);
  }

  resetForm(form: PalkiDispatchFormGroup, palkiDispatch: PalkiDispatchFormGroupInput): void {
    const palkiDispatchRawValue = this.convertPalkiDispatchToPalkiDispatchRawValue({ ...this.getFormDefaults(), ...palkiDispatch });
    form.reset({
      ...palkiDispatchRawValue,
      id: { value: palkiDispatchRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PalkiDispatchFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      pickupTime: currentTime,
      returnTime: currentTime,
      createdDate: currentTime,
    };
  }

  private convertPalkiDispatchRawValueToPalkiDispatch(
    rawPalkiDispatch: PalkiDispatchFormRawValue | NewPalkiDispatchFormRawValue,
  ): IPalkiDispatch | NewPalkiDispatch {
    return {
      ...rawPalkiDispatch,
      pickupTime: dayjs(rawPalkiDispatch.pickupTime, DATE_TIME_FORMAT),
      returnTime: dayjs(rawPalkiDispatch.returnTime, DATE_TIME_FORMAT),
      createdDate: dayjs(rawPalkiDispatch.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertPalkiDispatchToPalkiDispatchRawValue(
    palkiDispatch: IPalkiDispatch | (Partial<NewPalkiDispatch> & PalkiDispatchFormDefaults),
  ): PalkiDispatchFormRawValue | PartialWithRequiredKeyOf<NewPalkiDispatchFormRawValue> {
    return {
      ...palkiDispatch,
      pickupTime: palkiDispatch.pickupTime ? palkiDispatch.pickupTime.format(DATE_TIME_FORMAT) : undefined,
      returnTime: palkiDispatch.returnTime ? palkiDispatch.returnTime.format(DATE_TIME_FORMAT) : undefined,
      createdDate: palkiDispatch.createdDate ? palkiDispatch.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
