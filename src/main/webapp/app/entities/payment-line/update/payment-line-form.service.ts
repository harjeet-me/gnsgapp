import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IPaymentLine, NewPaymentLine } from '../payment-line.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPaymentLine for edit and NewPaymentLineFormGroupInput for create.
 */
type PaymentLineFormGroupInput = IPaymentLine | PartialWithRequiredKeyOf<NewPaymentLine>;

type PaymentLineFormDefaults = Pick<NewPaymentLine, 'id' | 'visibleToGranthi'>;

type PaymentLineFormGroupContent = {
  id: FormControl<IPaymentLine['id'] | NewPaymentLine['id']>;
  lineType: FormControl<IPaymentLine['lineType']>;
  lineDate: FormControl<IPaymentLine['lineDate']>;
  description: FormControl<IPaymentLine['description']>;
  quantity: FormControl<IPaymentLine['quantity']>;
  rate: FormControl<IPaymentLine['rate']>;
  amount: FormControl<IPaymentLine['amount']>;
  taxAmount: FormControl<IPaymentLine['taxAmount']>;
  netAmount: FormControl<IPaymentLine['netAmount']>;
  visibleToGranthi: FormControl<IPaymentLine['visibleToGranthi']>;
  notes: FormControl<IPaymentLine['notes']>;
  paymentBatch: FormControl<IPaymentLine['paymentBatch']>;
  granthi: FormControl<IPaymentLine['granthi']>;
  rosterDuty: FormControl<IPaymentLine['rosterDuty']>;
};

export type PaymentLineFormGroup = FormGroup<PaymentLineFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PaymentLineFormService {
  createPaymentLineFormGroup(paymentLine?: PaymentLineFormGroupInput): PaymentLineFormGroup {
    const paymentLineRawValue = {
      ...this.getFormDefaults(),
      ...(paymentLine ?? { id: null }),
    };
    return new FormGroup<PaymentLineFormGroupContent>({
      id: new FormControl(
        { value: paymentLineRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      lineType: new FormControl(paymentLineRawValue.lineType, {
        validators: [Validators.required],
      }),
      lineDate: new FormControl(paymentLineRawValue.lineDate, {
        validators: [Validators.required],
      }),
      description: new FormControl(paymentLineRawValue.description, {
        validators: [Validators.maxLength(255)],
      }),
      quantity: new FormControl(paymentLineRawValue.quantity, {
        validators: [Validators.min(0)],
      }),
      rate: new FormControl(paymentLineRawValue.rate, {
        validators: [Validators.min(0)],
      }),
      amount: new FormControl(paymentLineRawValue.amount, {
        validators: [Validators.required, Validators.min(0)],
      }),
      taxAmount: new FormControl(paymentLineRawValue.taxAmount, {
        validators: [Validators.min(0)],
      }),
      netAmount: new FormControl(paymentLineRawValue.netAmount, {
        validators: [Validators.min(0)],
      }),
      visibleToGranthi: new FormControl(paymentLineRawValue.visibleToGranthi),
      notes: new FormControl(paymentLineRawValue.notes),
      paymentBatch: new FormControl(paymentLineRawValue.paymentBatch, {
        validators: [Validators.required],
      }),
      granthi: new FormControl(paymentLineRawValue.granthi, {
        validators: [Validators.required],
      }),
      rosterDuty: new FormControl(paymentLineRawValue.rosterDuty),
    });
  }

  getPaymentLine(form: PaymentLineFormGroup): IPaymentLine | NewPaymentLine {
    return form.getRawValue() as IPaymentLine | NewPaymentLine;
  }

  resetForm(form: PaymentLineFormGroup, paymentLine: PaymentLineFormGroupInput): void {
    const paymentLineRawValue = { ...this.getFormDefaults(), ...paymentLine };
    form.reset({
      ...paymentLineRawValue,
      id: { value: paymentLineRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PaymentLineFormDefaults {
    return {
      id: null,
      visibleToGranthi: false,
    };
  }
}
