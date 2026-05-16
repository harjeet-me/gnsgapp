import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IBooking, NewBooking } from '../booking.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IBooking for edit and NewBookingFormGroupInput for create.
 */
type BookingFormGroupInput = IBooking | PartialWithRequiredKeyOf<NewBooking>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IBooking | NewBooking> = Omit<T, 'startTime' | 'endTime' | 'createdDate' | 'lastModifiedDate'> & {
  startTime?: string | null;
  endTime?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type BookingFormRawValue = FormValueOf<IBooking>;

type NewBookingFormRawValue = FormValueOf<NewBooking>;

type BookingFormDefaults = Pick<NewBooking, 'id' | 'startTime' | 'endTime' | 'createdDate' | 'lastModifiedDate' | 'archived'>;

type BookingFormGroupContent = {
  id: FormControl<BookingFormRawValue['id'] | NewBooking['id']>;
  referenceNo: FormControl<BookingFormRawValue['referenceNo']>;
  externalRefNo: FormControl<BookingFormRawValue['externalRefNo']>;
  category: FormControl<BookingFormRawValue['category']>;
  title: FormControl<BookingFormRawValue['title']>;
  requesterName: FormControl<BookingFormRawValue['requesterName']>;
  contactPerson: FormControl<BookingFormRawValue['contactPerson']>;
  phone: FormControl<BookingFormRawValue['phone']>;
  email: FormControl<BookingFormRawValue['email']>;
  bookingDate: FormControl<BookingFormRawValue['bookingDate']>;
  startTime: FormControl<BookingFormRawValue['startTime']>;
  endTime: FormControl<BookingFormRawValue['endTime']>;
  durationMinutes: FormControl<BookingFormRawValue['durationMinutes']>;
  status: FormControl<BookingFormRawValue['status']>;
  locationText: FormControl<BookingFormRawValue['locationText']>;
  address: FormControl<BookingFormRawValue['address']>;
  amount: FormControl<BookingFormRawValue['amount']>;
  depositPaid: FormControl<BookingFormRawValue['depositPaid']>;
  balanceDue: FormControl<BookingFormRawValue['balanceDue']>;
  paymentStatus: FormControl<BookingFormRawValue['paymentStatus']>;
  receiptNo: FormControl<BookingFormRawValue['receiptNo']>;
  sourceChannel: FormControl<BookingFormRawValue['sourceChannel']>;
  specialInstructions: FormControl<BookingFormRawValue['specialInstructions']>;
  internalNotes: FormControl<BookingFormRawValue['internalNotes']>;
  confirmationText: FormControl<BookingFormRawValue['confirmationText']>;
  extraData: FormControl<BookingFormRawValue['extraData']>;
  createdDate: FormControl<BookingFormRawValue['createdDate']>;
  createdBy: FormControl<BookingFormRawValue['createdBy']>;
  lastModifiedDate: FormControl<BookingFormRawValue['lastModifiedDate']>;
  lastModifiedBy: FormControl<BookingFormRawValue['lastModifiedBy']>;
  archived: FormControl<BookingFormRawValue['archived']>;
  programDefinition: FormControl<BookingFormRawValue['programDefinition']>;
  location: FormControl<BookingFormRawValue['location']>;
  assignedGranthi: FormControl<BookingFormRawValue['assignedGranthi']>;
};

export type BookingFormGroup = FormGroup<BookingFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class BookingFormService {
  createBookingFormGroup(booking?: BookingFormGroupInput): BookingFormGroup {
    const bookingRawValue = this.convertBookingToBookingRawValue({
      ...this.getFormDefaults(),
      ...(booking ?? { id: null }),
    });
    return new FormGroup<BookingFormGroupContent>({
      id: new FormControl(
        { value: bookingRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      referenceNo: new FormControl(bookingRawValue.referenceNo, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      externalRefNo: new FormControl(bookingRawValue.externalRefNo, {
        validators: [Validators.maxLength(80)],
      }),
      category: new FormControl(bookingRawValue.category, {
        validators: [Validators.required],
      }),
      title: new FormControl(bookingRawValue.title, {
        validators: [Validators.required, Validators.maxLength(180)],
      }),
      requesterName: new FormControl(bookingRawValue.requesterName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      contactPerson: new FormControl(bookingRawValue.contactPerson, {
        validators: [Validators.maxLength(150)],
      }),
      phone: new FormControl(bookingRawValue.phone, {
        validators: [Validators.maxLength(30)],
      }),
      email: new FormControl(bookingRawValue.email, {
        validators: [Validators.maxLength(120)],
      }),
      bookingDate: new FormControl(bookingRawValue.bookingDate, {
        validators: [Validators.required],
      }),
      startTime: new FormControl(bookingRawValue.startTime, {
        validators: [Validators.required],
      }),
      endTime: new FormControl(bookingRawValue.endTime, {
        validators: [Validators.required],
      }),
      durationMinutes: new FormControl(bookingRawValue.durationMinutes, {
        validators: [Validators.min(0)],
      }),
      status: new FormControl(bookingRawValue.status, {
        validators: [Validators.required],
      }),
      locationText: new FormControl(bookingRawValue.locationText, {
        validators: [Validators.maxLength(255)],
      }),
      address: new FormControl(bookingRawValue.address),
      amount: new FormControl(bookingRawValue.amount, {
        validators: [Validators.min(0)],
      }),
      depositPaid: new FormControl(bookingRawValue.depositPaid, {
        validators: [Validators.min(0)],
      }),
      balanceDue: new FormControl(bookingRawValue.balanceDue, {
        validators: [Validators.min(0)],
      }),
      paymentStatus: new FormControl(bookingRawValue.paymentStatus, {
        validators: [Validators.maxLength(50)],
      }),
      receiptNo: new FormControl(bookingRawValue.receiptNo, {
        validators: [Validators.maxLength(80)],
      }),
      sourceChannel: new FormControl(bookingRawValue.sourceChannel, {
        validators: [Validators.maxLength(80)],
      }),
      specialInstructions: new FormControl(bookingRawValue.specialInstructions),
      internalNotes: new FormControl(bookingRawValue.internalNotes),
      confirmationText: new FormControl(bookingRawValue.confirmationText),
      extraData: new FormControl(bookingRawValue.extraData),
      createdDate: new FormControl(bookingRawValue.createdDate),
      createdBy: new FormControl(bookingRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      lastModifiedDate: new FormControl(bookingRawValue.lastModifiedDate),
      lastModifiedBy: new FormControl(bookingRawValue.lastModifiedBy, {
        validators: [Validators.maxLength(100)],
      }),
      archived: new FormControl(bookingRawValue.archived),
      programDefinition: new FormControl(bookingRawValue.programDefinition),
      location: new FormControl(bookingRawValue.location, {
        validators: [Validators.required],
      }),
      assignedGranthi: new FormControl(bookingRawValue.assignedGranthi),
    });
  }

  getBooking(form: BookingFormGroup): IBooking | NewBooking {
    return this.convertBookingRawValueToBooking(form.getRawValue() as BookingFormRawValue | NewBookingFormRawValue);
  }

  resetForm(form: BookingFormGroup, booking: BookingFormGroupInput): void {
    const bookingRawValue = this.convertBookingToBookingRawValue({ ...this.getFormDefaults(), ...booking });
    form.reset({
      ...bookingRawValue,
      id: { value: bookingRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): BookingFormDefaults {
    const currentTime = dayjs();
    const defaultStartTime = currentTime.hour(10).minute(0).second(0).millisecond(0);

    return {
      id: null,
      startTime: defaultStartTime,
      endTime: defaultStartTime.add(1, 'hour'),
      createdDate: currentTime,
      lastModifiedDate: currentTime,
      archived: false,
    };
  }

  private convertBookingRawValueToBooking(rawBooking: BookingFormRawValue | NewBookingFormRawValue): IBooking | NewBooking {
    return {
      ...rawBooking,
      startTime: dayjs(rawBooking.startTime, DATE_TIME_FORMAT),
      endTime: dayjs(rawBooking.endTime, DATE_TIME_FORMAT),
      createdDate: dayjs(rawBooking.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawBooking.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertBookingToBookingRawValue(
    booking: IBooking | (Partial<NewBooking> & BookingFormDefaults),
  ): BookingFormRawValue | PartialWithRequiredKeyOf<NewBookingFormRawValue> {
    return {
      ...booking,
      startTime: booking.startTime ? booking.startTime.format(DATE_TIME_FORMAT) : undefined,
      endTime: booking.endTime ? booking.endTime.format(DATE_TIME_FORMAT) : undefined,
      createdDate: booking.createdDate ? booking.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: booking.lastModifiedDate ? booking.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
