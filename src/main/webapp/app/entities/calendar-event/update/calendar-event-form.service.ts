import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ICalendarEvent, NewCalendarEvent } from '../calendar-event.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICalendarEvent for edit and NewCalendarEventFormGroupInput for create.
 */
type CalendarEventFormGroupInput = ICalendarEvent | PartialWithRequiredKeyOf<NewCalendarEvent>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICalendarEvent | NewCalendarEvent> = Omit<
  T,
  'startDateTime' | 'endDateTime' | 'createdDate' | 'lastModifiedDate'
> & {
  startDateTime?: string | null;
  endDateTime?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type CalendarEventFormRawValue = FormValueOf<ICalendarEvent>;

type NewCalendarEventFormRawValue = FormValueOf<NewCalendarEvent>;

type CalendarEventFormDefaults = Pick<
  NewCalendarEvent,
  | 'id'
  | 'startDateTime'
  | 'endDateTime'
  | 'allDay'
  | 'isPrivate'
  | 'visibleToPublic'
  | 'visibleToGranthi'
  | 'createdDate'
  | 'lastModifiedDate'
>;

type CalendarEventFormGroupContent = {
  id: FormControl<CalendarEventFormRawValue['id'] | NewCalendarEvent['id']>;
  eventType: FormControl<CalendarEventFormRawValue['eventType']>;
  referenceType: FormControl<CalendarEventFormRawValue['referenceType']>;
  referenceNo: FormControl<CalendarEventFormRawValue['referenceNo']>;
  title: FormControl<CalendarEventFormRawValue['title']>;
  description: FormControl<CalendarEventFormRawValue['description']>;
  startDateTime: FormControl<CalendarEventFormRawValue['startDateTime']>;
  endDateTime: FormControl<CalendarEventFormRawValue['endDateTime']>;
  allDay: FormControl<CalendarEventFormRawValue['allDay']>;
  locationText: FormControl<CalendarEventFormRawValue['locationText']>;
  status: FormControl<CalendarEventFormRawValue['status']>;
  colorCode: FormControl<CalendarEventFormRawValue['colorCode']>;
  displayOrder: FormControl<CalendarEventFormRawValue['displayOrder']>;
  isPrivate: FormControl<CalendarEventFormRawValue['isPrivate']>;
  visibleToPublic: FormControl<CalendarEventFormRawValue['visibleToPublic']>;
  visibleToGranthi: FormControl<CalendarEventFormRawValue['visibleToGranthi']>;
  extraData: FormControl<CalendarEventFormRawValue['extraData']>;
  createdDate: FormControl<CalendarEventFormRawValue['createdDate']>;
  lastModifiedDate: FormControl<CalendarEventFormRawValue['lastModifiedDate']>;
  booking: FormControl<CalendarEventFormRawValue['booking']>;
  anandKarajBooking: FormControl<CalendarEventFormRawValue['anandKarajBooking']>;
  rosterDuty: FormControl<CalendarEventFormRawValue['rosterDuty']>;
};

export type CalendarEventFormGroup = FormGroup<CalendarEventFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CalendarEventFormService {
  createCalendarEventFormGroup(calendarEvent?: CalendarEventFormGroupInput): CalendarEventFormGroup {
    const calendarEventRawValue = this.convertCalendarEventToCalendarEventRawValue({
      ...this.getFormDefaults(),
      ...(calendarEvent ?? { id: null }),
    });
    return new FormGroup<CalendarEventFormGroupContent>({
      id: new FormControl(
        { value: calendarEventRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      eventType: new FormControl(calendarEventRawValue.eventType, {
        validators: [Validators.required],
      }),
      referenceType: new FormControl(calendarEventRawValue.referenceType, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(calendarEventRawValue.referenceNo, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      title: new FormControl(calendarEventRawValue.title, {
        validators: [Validators.required, Validators.maxLength(180)],
      }),
      description: new FormControl(calendarEventRawValue.description),
      startDateTime: new FormControl(calendarEventRawValue.startDateTime, {
        validators: [Validators.required],
      }),
      endDateTime: new FormControl(calendarEventRawValue.endDateTime, {
        validators: [Validators.required],
      }),
      allDay: new FormControl(calendarEventRawValue.allDay),
      locationText: new FormControl(calendarEventRawValue.locationText, {
        validators: [Validators.maxLength(255)],
      }),
      status: new FormControl(calendarEventRawValue.status, {
        validators: [Validators.maxLength(50)],
      }),
      colorCode: new FormControl(calendarEventRawValue.colorCode, {
        validators: [Validators.maxLength(30)],
      }),
      displayOrder: new FormControl(calendarEventRawValue.displayOrder),
      isPrivate: new FormControl(calendarEventRawValue.isPrivate),
      visibleToPublic: new FormControl(calendarEventRawValue.visibleToPublic),
      visibleToGranthi: new FormControl(calendarEventRawValue.visibleToGranthi),
      extraData: new FormControl(calendarEventRawValue.extraData),
      createdDate: new FormControl(calendarEventRawValue.createdDate),
      lastModifiedDate: new FormControl(calendarEventRawValue.lastModifiedDate),
      booking: new FormControl(calendarEventRawValue.booking),
      anandKarajBooking: new FormControl(calendarEventRawValue.anandKarajBooking),
      rosterDuty: new FormControl(calendarEventRawValue.rosterDuty),
    });
  }

  getCalendarEvent(form: CalendarEventFormGroup): ICalendarEvent | NewCalendarEvent {
    return this.convertCalendarEventRawValueToCalendarEvent(form.getRawValue() as CalendarEventFormRawValue | NewCalendarEventFormRawValue);
  }

  resetForm(form: CalendarEventFormGroup, calendarEvent: CalendarEventFormGroupInput): void {
    const calendarEventRawValue = this.convertCalendarEventToCalendarEventRawValue({ ...this.getFormDefaults(), ...calendarEvent });
    form.reset({
      ...calendarEventRawValue,
      id: { value: calendarEventRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): CalendarEventFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      startDateTime: currentTime,
      endDateTime: currentTime,
      allDay: false,
      isPrivate: false,
      visibleToPublic: false,
      visibleToGranthi: false,
      createdDate: currentTime,
      lastModifiedDate: currentTime,
    };
  }

  private convertCalendarEventRawValueToCalendarEvent(
    rawCalendarEvent: CalendarEventFormRawValue | NewCalendarEventFormRawValue,
  ): ICalendarEvent | NewCalendarEvent {
    return {
      ...rawCalendarEvent,
      startDateTime: dayjs(rawCalendarEvent.startDateTime, DATE_TIME_FORMAT),
      endDateTime: dayjs(rawCalendarEvent.endDateTime, DATE_TIME_FORMAT),
      createdDate: dayjs(rawCalendarEvent.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawCalendarEvent.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertCalendarEventToCalendarEventRawValue(
    calendarEvent: ICalendarEvent | (Partial<NewCalendarEvent> & CalendarEventFormDefaults),
  ): CalendarEventFormRawValue | PartialWithRequiredKeyOf<NewCalendarEventFormRawValue> {
    return {
      ...calendarEvent,
      startDateTime: calendarEvent.startDateTime ? calendarEvent.startDateTime.format(DATE_TIME_FORMAT) : undefined,
      endDateTime: calendarEvent.endDateTime ? calendarEvent.endDateTime.format(DATE_TIME_FORMAT) : undefined,
      createdDate: calendarEvent.createdDate ? calendarEvent.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: calendarEvent.lastModifiedDate ? calendarEvent.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
