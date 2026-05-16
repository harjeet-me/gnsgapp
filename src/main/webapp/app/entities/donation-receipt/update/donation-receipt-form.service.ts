import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IDonationReceipt, NewDonationReceipt } from '../donation-receipt.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDonationReceipt for edit and NewDonationReceiptFormGroupInput for create.
 */
type DonationReceiptFormGroupInput = IDonationReceipt | PartialWithRequiredKeyOf<NewDonationReceipt>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IDonationReceipt | NewDonationReceipt> = Omit<T, 'emailedAt' | 'createdDate'> & {
  emailedAt?: string | null;
  createdDate?: string | null;
};

type DonationReceiptFormRawValue = FormValueOf<IDonationReceipt>;

type NewDonationReceiptFormRawValue = FormValueOf<NewDonationReceipt>;

type DonationReceiptFormDefaults = Pick<NewDonationReceipt, 'id' | 'emailedAt' | 'createdDate'>;

type DonationReceiptFormGroupContent = {
  id: FormControl<DonationReceiptFormRawValue['id'] | NewDonationReceipt['id']>;
  receiptNo: FormControl<DonationReceiptFormRawValue['receiptNo']>;
  donorName: FormControl<DonationReceiptFormRawValue['donorName']>;
  donorPhone: FormControl<DonationReceiptFormRawValue['donorPhone']>;
  donorEmail: FormControl<DonationReceiptFormRawValue['donorEmail']>;
  donorAddress: FormControl<DonationReceiptFormRawValue['donorAddress']>;
  donationDate: FormControl<DonationReceiptFormRawValue['donationDate']>;
  amount: FormControl<DonationReceiptFormRawValue['amount']>;
  donationCategory: FormControl<DonationReceiptFormRawValue['donationCategory']>;
  paymentMethod: FormControl<DonationReceiptFormRawValue['paymentMethod']>;
  referenceType: FormControl<DonationReceiptFormRawValue['referenceType']>;
  referenceNo: FormControl<DonationReceiptFormRawValue['referenceNo']>;
  status: FormControl<DonationReceiptFormRawValue['status']>;
  receiptText: FormControl<DonationReceiptFormRawValue['receiptText']>;
  emailedAt: FormControl<DonationReceiptFormRawValue['emailedAt']>;
  issuedBy: FormControl<DonationReceiptFormRawValue['issuedBy']>;
  notes: FormControl<DonationReceiptFormRawValue['notes']>;
  createdDate: FormControl<DonationReceiptFormRawValue['createdDate']>;
  createdBy: FormControl<DonationReceiptFormRawValue['createdBy']>;
};

export type DonationReceiptFormGroup = FormGroup<DonationReceiptFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DonationReceiptFormService {
  createDonationReceiptFormGroup(donationReceipt?: DonationReceiptFormGroupInput): DonationReceiptFormGroup {
    const donationReceiptRawValue = this.convertDonationReceiptToDonationReceiptRawValue({
      ...this.getFormDefaults(),
      ...(donationReceipt ?? { id: null }),
    });
    return new FormGroup<DonationReceiptFormGroupContent>({
      id: new FormControl(
        { value: donationReceiptRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      receiptNo: new FormControl(donationReceiptRawValue.receiptNo, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      donorName: new FormControl(donationReceiptRawValue.donorName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      donorPhone: new FormControl(donationReceiptRawValue.donorPhone, {
        validators: [Validators.maxLength(30)],
      }),
      donorEmail: new FormControl(donationReceiptRawValue.donorEmail, {
        validators: [Validators.maxLength(120)],
      }),
      donorAddress: new FormControl(donationReceiptRawValue.donorAddress),
      donationDate: new FormControl(donationReceiptRawValue.donationDate, {
        validators: [Validators.required],
      }),
      amount: new FormControl(donationReceiptRawValue.amount, {
        validators: [Validators.required, Validators.min(0)],
      }),
      donationCategory: new FormControl(donationReceiptRawValue.donationCategory, {
        validators: [Validators.maxLength(100)],
      }),
      paymentMethod: new FormControl(donationReceiptRawValue.paymentMethod, {
        validators: [Validators.maxLength(80)],
      }),
      referenceType: new FormControl(donationReceiptRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(donationReceiptRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      status: new FormControl(donationReceiptRawValue.status, {
        validators: [Validators.required],
      }),
      receiptText: new FormControl(donationReceiptRawValue.receiptText),
      emailedAt: new FormControl(donationReceiptRawValue.emailedAt),
      issuedBy: new FormControl(donationReceiptRawValue.issuedBy, {
        validators: [Validators.maxLength(100)],
      }),
      notes: new FormControl(donationReceiptRawValue.notes),
      createdDate: new FormControl(donationReceiptRawValue.createdDate),
      createdBy: new FormControl(donationReceiptRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getDonationReceipt(form: DonationReceiptFormGroup): IDonationReceipt | NewDonationReceipt {
    return this.convertDonationReceiptRawValueToDonationReceipt(
      form.getRawValue() as DonationReceiptFormRawValue | NewDonationReceiptFormRawValue,
    );
  }

  resetForm(form: DonationReceiptFormGroup, donationReceipt: DonationReceiptFormGroupInput): void {
    const donationReceiptRawValue = this.convertDonationReceiptToDonationReceiptRawValue({ ...this.getFormDefaults(), ...donationReceipt });
    form.reset({
      ...donationReceiptRawValue,
      id: { value: donationReceiptRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): DonationReceiptFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      emailedAt: currentTime,
      createdDate: currentTime,
    };
  }

  private convertDonationReceiptRawValueToDonationReceipt(
    rawDonationReceipt: DonationReceiptFormRawValue | NewDonationReceiptFormRawValue,
  ): IDonationReceipt | NewDonationReceipt {
    return {
      ...rawDonationReceipt,
      emailedAt: dayjs(rawDonationReceipt.emailedAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawDonationReceipt.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertDonationReceiptToDonationReceiptRawValue(
    donationReceipt: IDonationReceipt | (Partial<NewDonationReceipt> & DonationReceiptFormDefaults),
  ): DonationReceiptFormRawValue | PartialWithRequiredKeyOf<NewDonationReceiptFormRawValue> {
    return {
      ...donationReceipt,
      emailedAt: donationReceipt.emailedAt ? donationReceipt.emailedAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: donationReceipt.createdDate ? donationReceipt.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
