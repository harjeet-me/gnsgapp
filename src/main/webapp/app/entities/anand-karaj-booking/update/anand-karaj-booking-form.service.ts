import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IAnandKarajBooking, NewAnandKarajBooking } from '../anand-karaj-booking.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAnandKarajBooking for edit and NewAnandKarajBookingFormGroupInput for create.
 */
type AnandKarajBookingFormGroupInput = IAnandKarajBooking | PartialWithRequiredKeyOf<NewAnandKarajBooking>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAnandKarajBooking | NewAnandKarajBooking> = Omit<
  T,
  'startTime' | 'endTime' | 'createdDate' | 'lastModifiedDate'
> & {
  startTime?: string | null;
  endTime?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type AnandKarajBookingFormRawValue = FormValueOf<IAnandKarajBooking>;

type NewAnandKarajBookingFormRawValue = FormValueOf<NewAnandKarajBooking>;

type AnandKarajBookingFormDefaults = Pick<
  NewAnandKarajBooking,
  'id' | 'startTime' | 'endTime' | 'createdDate' | 'lastModifiedDate' | 'archived'
>;

type AnandKarajBookingFormGroupContent = {
  id: FormControl<AnandKarajBookingFormRawValue['id'] | NewAnandKarajBooking['id']>;
  referenceNo: FormControl<AnandKarajBookingFormRawValue['referenceNo']>;
  externalRefNo: FormControl<AnandKarajBookingFormRawValue['externalRefNo']>;
  title: FormControl<AnandKarajBookingFormRawValue['title']>;
  anandKarajDate: FormControl<AnandKarajBookingFormRawValue['anandKarajDate']>;
  startTime: FormControl<AnandKarajBookingFormRawValue['startTime']>;
  endTime: FormControl<AnandKarajBookingFormRawValue['endTime']>;
  durationMinutes: FormControl<AnandKarajBookingFormRawValue['durationMinutes']>;
  status: FormControl<AnandKarajBookingFormRawValue['status']>;
  contactPerson: FormControl<AnandKarajBookingFormRawValue['contactPerson']>;
  phone: FormControl<AnandKarajBookingFormRawValue['phone']>;
  email: FormControl<AnandKarajBookingFormRawValue['email']>;
  locationText: FormControl<AnandKarajBookingFormRawValue['locationText']>;
  address: FormControl<AnandKarajBookingFormRawValue['address']>;
  groomName: FormControl<AnandKarajBookingFormRawValue['groomName']>;
  groomFatherName: FormControl<AnandKarajBookingFormRawValue['groomFatherName']>;
  groomMotherName: FormControl<AnandKarajBookingFormRawValue['groomMotherName']>;
  groomAddress: FormControl<AnandKarajBookingFormRawValue['groomAddress']>;
  brideName: FormControl<AnandKarajBookingFormRawValue['brideName']>;
  brideFatherName: FormControl<AnandKarajBookingFormRawValue['brideFatherName']>;
  brideMotherName: FormControl<AnandKarajBookingFormRawValue['brideMotherName']>;
  brideAddress: FormControl<AnandKarajBookingFormRawValue['brideAddress']>;
  amount: FormControl<AnandKarajBookingFormRawValue['amount']>;
  depositPaid: FormControl<AnandKarajBookingFormRawValue['depositPaid']>;
  balanceDue: FormControl<AnandKarajBookingFormRawValue['balanceDue']>;
  paymentStatus: FormControl<AnandKarajBookingFormRawValue['paymentStatus']>;
  receiptNo: FormControl<AnandKarajBookingFormRawValue['receiptNo']>;
  sourceChannel: FormControl<AnandKarajBookingFormRawValue['sourceChannel']>;
  specialInstructions: FormControl<AnandKarajBookingFormRawValue['specialInstructions']>;
  internalNotes: FormControl<AnandKarajBookingFormRawValue['internalNotes']>;
  confirmationText: FormControl<AnandKarajBookingFormRawValue['confirmationText']>;
  extraData: FormControl<AnandKarajBookingFormRawValue['extraData']>;
  createdDate: FormControl<AnandKarajBookingFormRawValue['createdDate']>;
  createdBy: FormControl<AnandKarajBookingFormRawValue['createdBy']>;
  lastModifiedDate: FormControl<AnandKarajBookingFormRawValue['lastModifiedDate']>;
  lastModifiedBy: FormControl<AnandKarajBookingFormRawValue['lastModifiedBy']>;
  archived: FormControl<AnandKarajBookingFormRawValue['archived']>;
  location: FormControl<AnandKarajBookingFormRawValue['location']>;
  assignedGranthi: FormControl<AnandKarajBookingFormRawValue['assignedGranthi']>;
};

export type AnandKarajBookingFormGroup = FormGroup<AnandKarajBookingFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AnandKarajBookingFormService {
  createAnandKarajBookingFormGroup(anandKarajBooking?: AnandKarajBookingFormGroupInput): AnandKarajBookingFormGroup {
    const anandKarajBookingRawValue = this.convertAnandKarajBookingToAnandKarajBookingRawValue({
      ...this.getFormDefaults(),
      ...(anandKarajBooking ?? { id: null }),
    });
    return new FormGroup<AnandKarajBookingFormGroupContent>({
      id: new FormControl(
        { value: anandKarajBookingRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      referenceNo: new FormControl(anandKarajBookingRawValue.referenceNo, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      externalRefNo: new FormControl(anandKarajBookingRawValue.externalRefNo, {
        validators: [Validators.maxLength(80)],
      }),
      title: new FormControl(anandKarajBookingRawValue.title, {
        validators: [Validators.required, Validators.maxLength(180)],
      }),
      anandKarajDate: new FormControl(anandKarajBookingRawValue.anandKarajDate, {
        validators: [Validators.required],
      }),
      startTime: new FormControl(anandKarajBookingRawValue.startTime, {
        validators: [Validators.required],
      }),
      endTime: new FormControl(anandKarajBookingRawValue.endTime, {
        validators: [Validators.required],
      }),
      durationMinutes: new FormControl(anandKarajBookingRawValue.durationMinutes, {
        validators: [Validators.min(0)],
      }),
      status: new FormControl(anandKarajBookingRawValue.status, {
        validators: [Validators.required],
      }),
      contactPerson: new FormControl(anandKarajBookingRawValue.contactPerson, {
        validators: [Validators.maxLength(150)],
      }),
      phone: new FormControl(anandKarajBookingRawValue.phone, {
        validators: [Validators.maxLength(30)],
      }),
      email: new FormControl(anandKarajBookingRawValue.email, {
        validators: [Validators.maxLength(120)],
      }),
      locationText: new FormControl(anandKarajBookingRawValue.locationText, {
        validators: [Validators.maxLength(255)],
      }),
      address: new FormControl(anandKarajBookingRawValue.address),
      groomName: new FormControl(anandKarajBookingRawValue.groomName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      groomFatherName: new FormControl(anandKarajBookingRawValue.groomFatherName, {
        validators: [Validators.maxLength(150)],
      }),
      groomMotherName: new FormControl(anandKarajBookingRawValue.groomMotherName, {
        validators: [Validators.maxLength(150)],
      }),
      groomAddress: new FormControl(anandKarajBookingRawValue.groomAddress),
      brideName: new FormControl(anandKarajBookingRawValue.brideName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      brideFatherName: new FormControl(anandKarajBookingRawValue.brideFatherName, {
        validators: [Validators.maxLength(150)],
      }),
      brideMotherName: new FormControl(anandKarajBookingRawValue.brideMotherName, {
        validators: [Validators.maxLength(150)],
      }),
      brideAddress: new FormControl(anandKarajBookingRawValue.brideAddress),
      amount: new FormControl(anandKarajBookingRawValue.amount, {
        validators: [Validators.min(0)],
      }),
      depositPaid: new FormControl(anandKarajBookingRawValue.depositPaid, {
        validators: [Validators.min(0)],
      }),
      balanceDue: new FormControl(anandKarajBookingRawValue.balanceDue, {
        validators: [Validators.min(0)],
      }),
      paymentStatus: new FormControl(anandKarajBookingRawValue.paymentStatus, {
        validators: [Validators.maxLength(50)],
      }),
      receiptNo: new FormControl(anandKarajBookingRawValue.receiptNo, {
        validators: [Validators.maxLength(80)],
      }),
      sourceChannel: new FormControl(anandKarajBookingRawValue.sourceChannel, {
        validators: [Validators.maxLength(80)],
      }),
      specialInstructions: new FormControl(anandKarajBookingRawValue.specialInstructions),
      internalNotes: new FormControl(anandKarajBookingRawValue.internalNotes),
      confirmationText: new FormControl(anandKarajBookingRawValue.confirmationText),
      extraData: new FormControl(anandKarajBookingRawValue.extraData),
      createdDate: new FormControl(anandKarajBookingRawValue.createdDate),
      createdBy: new FormControl(anandKarajBookingRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      lastModifiedDate: new FormControl(anandKarajBookingRawValue.lastModifiedDate),
      lastModifiedBy: new FormControl(anandKarajBookingRawValue.lastModifiedBy, {
        validators: [Validators.maxLength(100)],
      }),
      archived: new FormControl(anandKarajBookingRawValue.archived),
      location: new FormControl(anandKarajBookingRawValue.location),
      assignedGranthi: new FormControl(anandKarajBookingRawValue.assignedGranthi),
    });
  }

  getAnandKarajBooking(form: AnandKarajBookingFormGroup): IAnandKarajBooking | NewAnandKarajBooking {
    return this.convertAnandKarajBookingRawValueToAnandKarajBooking(
      form.getRawValue() as AnandKarajBookingFormRawValue | NewAnandKarajBookingFormRawValue,
    );
  }

  resetForm(form: AnandKarajBookingFormGroup, anandKarajBooking: AnandKarajBookingFormGroupInput): void {
    const anandKarajBookingRawValue = this.convertAnandKarajBookingToAnandKarajBookingRawValue({
      ...this.getFormDefaults(),
      ...anandKarajBooking,
    });
    form.reset({
      ...anandKarajBookingRawValue,
      id: { value: anandKarajBookingRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AnandKarajBookingFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      startTime: currentTime,
      endTime: currentTime,
      createdDate: currentTime,
      lastModifiedDate: currentTime,
      archived: false,
    };
  }

  private convertAnandKarajBookingRawValueToAnandKarajBooking(
    rawAnandKarajBooking: AnandKarajBookingFormRawValue | NewAnandKarajBookingFormRawValue,
  ): IAnandKarajBooking | NewAnandKarajBooking {
    return {
      ...rawAnandKarajBooking,
      startTime: dayjs(rawAnandKarajBooking.startTime, DATE_TIME_FORMAT),
      endTime: dayjs(rawAnandKarajBooking.endTime, DATE_TIME_FORMAT),
      createdDate: dayjs(rawAnandKarajBooking.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawAnandKarajBooking.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertAnandKarajBookingToAnandKarajBookingRawValue(
    anandKarajBooking: IAnandKarajBooking | (Partial<NewAnandKarajBooking> & AnandKarajBookingFormDefaults),
  ): AnandKarajBookingFormRawValue | PartialWithRequiredKeyOf<NewAnandKarajBookingFormRawValue> {
    return {
      ...anandKarajBooking,
      startTime: anandKarajBooking.startTime ? anandKarajBooking.startTime.format(DATE_TIME_FORMAT) : undefined,
      endTime: anandKarajBooking.endTime ? anandKarajBooking.endTime.format(DATE_TIME_FORMAT) : undefined,
      createdDate: anandKarajBooking.createdDate ? anandKarajBooking.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: anandKarajBooking.lastModifiedDate ? anandKarajBooking.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
