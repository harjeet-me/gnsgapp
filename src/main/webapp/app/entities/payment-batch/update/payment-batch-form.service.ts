import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IPaymentBatch, NewPaymentBatch } from '../payment-batch.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPaymentBatch for edit and NewPaymentBatchFormGroupInput for create.
 */
type PaymentBatchFormGroupInput = IPaymentBatch | PartialWithRequiredKeyOf<NewPaymentBatch>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPaymentBatch | NewPaymentBatch> = Omit<T, 'approvedDate' | 'paidDate' | 'createdDate' | 'lastModifiedDate'> & {
  approvedDate?: string | null;
  paidDate?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type PaymentBatchFormRawValue = FormValueOf<IPaymentBatch>;

type NewPaymentBatchFormRawValue = FormValueOf<NewPaymentBatch>;

type PaymentBatchFormDefaults = Pick<NewPaymentBatch, 'id' | 'approvedDate' | 'paidDate' | 'createdDate' | 'lastModifiedDate' | 'archived'>;

type PaymentBatchFormGroupContent = {
  id: FormControl<PaymentBatchFormRawValue['id'] | NewPaymentBatch['id']>;
  batchNo: FormControl<PaymentBatchFormRawValue['batchNo']>;
  periodStartDate: FormControl<PaymentBatchFormRawValue['periodStartDate']>;
  periodEndDate: FormControl<PaymentBatchFormRawValue['periodEndDate']>;
  totalLines: FormControl<PaymentBatchFormRawValue['totalLines']>;
  totalDuties: FormControl<PaymentBatchFormRawValue['totalDuties']>;
  totalAmount: FormControl<PaymentBatchFormRawValue['totalAmount']>;
  status: FormControl<PaymentBatchFormRawValue['status']>;
  approvedBy: FormControl<PaymentBatchFormRawValue['approvedBy']>;
  approvedDate: FormControl<PaymentBatchFormRawValue['approvedDate']>;
  paidDate: FormControl<PaymentBatchFormRawValue['paidDate']>;
  paymentMethod: FormControl<PaymentBatchFormRawValue['paymentMethod']>;
  notes: FormControl<PaymentBatchFormRawValue['notes']>;
  createdDate: FormControl<PaymentBatchFormRawValue['createdDate']>;
  createdBy: FormControl<PaymentBatchFormRawValue['createdBy']>;
  lastModifiedDate: FormControl<PaymentBatchFormRawValue['lastModifiedDate']>;
  lastModifiedBy: FormControl<PaymentBatchFormRawValue['lastModifiedBy']>;
  archived: FormControl<PaymentBatchFormRawValue['archived']>;
};

export type PaymentBatchFormGroup = FormGroup<PaymentBatchFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PaymentBatchFormService {
  createPaymentBatchFormGroup(paymentBatch?: PaymentBatchFormGroupInput): PaymentBatchFormGroup {
    const paymentBatchRawValue = this.convertPaymentBatchToPaymentBatchRawValue({
      ...this.getFormDefaults(),
      ...(paymentBatch ?? { id: null }),
    });
    return new FormGroup<PaymentBatchFormGroupContent>({
      id: new FormControl(
        { value: paymentBatchRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      batchNo: new FormControl(paymentBatchRawValue.batchNo, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      periodStartDate: new FormControl(paymentBatchRawValue.periodStartDate, {
        validators: [Validators.required],
      }),
      periodEndDate: new FormControl(paymentBatchRawValue.periodEndDate, {
        validators: [Validators.required],
      }),
      totalLines: new FormControl(paymentBatchRawValue.totalLines, {
        validators: [Validators.min(0)],
      }),
      totalDuties: new FormControl(paymentBatchRawValue.totalDuties, {
        validators: [Validators.min(0)],
      }),
      totalAmount: new FormControl(paymentBatchRawValue.totalAmount, {
        validators: [Validators.min(0)],
      }),
      status: new FormControl(paymentBatchRawValue.status, {
        validators: [Validators.required],
      }),
      approvedBy: new FormControl(paymentBatchRawValue.approvedBy, {
        validators: [Validators.maxLength(100)],
      }),
      approvedDate: new FormControl(paymentBatchRawValue.approvedDate),
      paidDate: new FormControl(paymentBatchRawValue.paidDate),
      paymentMethod: new FormControl(paymentBatchRawValue.paymentMethod, {
        validators: [Validators.maxLength(100)],
      }),
      notes: new FormControl(paymentBatchRawValue.notes),
      createdDate: new FormControl(paymentBatchRawValue.createdDate),
      createdBy: new FormControl(paymentBatchRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      lastModifiedDate: new FormControl(paymentBatchRawValue.lastModifiedDate),
      lastModifiedBy: new FormControl(paymentBatchRawValue.lastModifiedBy, {
        validators: [Validators.maxLength(100)],
      }),
      archived: new FormControl(paymentBatchRawValue.archived),
    });
  }

  getPaymentBatch(form: PaymentBatchFormGroup): IPaymentBatch | NewPaymentBatch {
    return this.convertPaymentBatchRawValueToPaymentBatch(form.getRawValue() as PaymentBatchFormRawValue | NewPaymentBatchFormRawValue);
  }

  resetForm(form: PaymentBatchFormGroup, paymentBatch: PaymentBatchFormGroupInput): void {
    const paymentBatchRawValue = this.convertPaymentBatchToPaymentBatchRawValue({ ...this.getFormDefaults(), ...paymentBatch });
    form.reset({
      ...paymentBatchRawValue,
      id: { value: paymentBatchRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PaymentBatchFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      approvedDate: currentTime,
      paidDate: currentTime,
      createdDate: currentTime,
      lastModifiedDate: currentTime,
      archived: false,
    };
  }

  private convertPaymentBatchRawValueToPaymentBatch(
    rawPaymentBatch: PaymentBatchFormRawValue | NewPaymentBatchFormRawValue,
  ): IPaymentBatch | NewPaymentBatch {
    return {
      ...rawPaymentBatch,
      approvedDate: dayjs(rawPaymentBatch.approvedDate, DATE_TIME_FORMAT),
      paidDate: dayjs(rawPaymentBatch.paidDate, DATE_TIME_FORMAT),
      createdDate: dayjs(rawPaymentBatch.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawPaymentBatch.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertPaymentBatchToPaymentBatchRawValue(
    paymentBatch: IPaymentBatch | (Partial<NewPaymentBatch> & PaymentBatchFormDefaults),
  ): PaymentBatchFormRawValue | PartialWithRequiredKeyOf<NewPaymentBatchFormRawValue> {
    return {
      ...paymentBatch,
      approvedDate: paymentBatch.approvedDate ? paymentBatch.approvedDate.format(DATE_TIME_FORMAT) : undefined,
      paidDate: paymentBatch.paidDate ? paymentBatch.paidDate.format(DATE_TIME_FORMAT) : undefined,
      createdDate: paymentBatch.createdDate ? paymentBatch.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: paymentBatch.lastModifiedDate ? paymentBatch.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
