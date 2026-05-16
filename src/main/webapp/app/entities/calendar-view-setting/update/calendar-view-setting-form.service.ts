import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ICalendarViewSetting, NewCalendarViewSetting } from '../calendar-view-setting.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICalendarViewSetting for edit and NewCalendarViewSettingFormGroupInput for create.
 */
type CalendarViewSettingFormGroupInput = ICalendarViewSetting | PartialWithRequiredKeyOf<NewCalendarViewSetting>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICalendarViewSetting | NewCalendarViewSetting> = Omit<T, 'createdDate'> & {
  createdDate?: string | null;
};

type CalendarViewSettingFormRawValue = FormValueOf<ICalendarViewSetting>;

type NewCalendarViewSettingFormRawValue = FormValueOf<NewCalendarViewSetting>;

type CalendarViewSettingFormDefaults = Pick<
  NewCalendarViewSetting,
  | 'id'
  | 'isDefault'
  | 'showProgramBookings'
  | 'showAnandKarajBookings'
  | 'showRosterDuties'
  | 'showVolunteerDuties'
  | 'showPalkiDispatch'
  | 'showCancelledEvents'
  | 'createdDate'
>;

type CalendarViewSettingFormGroupContent = {
  id: FormControl<CalendarViewSettingFormRawValue['id'] | NewCalendarViewSetting['id']>;
  viewName: FormControl<CalendarViewSettingFormRawValue['viewName']>;
  viewType: FormControl<CalendarViewSettingFormRawValue['viewType']>;
  isDefault: FormControl<CalendarViewSettingFormRawValue['isDefault']>;
  showProgramBookings: FormControl<CalendarViewSettingFormRawValue['showProgramBookings']>;
  showAnandKarajBookings: FormControl<CalendarViewSettingFormRawValue['showAnandKarajBookings']>;
  showRosterDuties: FormControl<CalendarViewSettingFormRawValue['showRosterDuties']>;
  showVolunteerDuties: FormControl<CalendarViewSettingFormRawValue['showVolunteerDuties']>;
  showPalkiDispatch: FormControl<CalendarViewSettingFormRawValue['showPalkiDispatch']>;
  showCancelledEvents: FormControl<CalendarViewSettingFormRawValue['showCancelledEvents']>;
  defaultStartHour: FormControl<CalendarViewSettingFormRawValue['defaultStartHour']>;
  defaultEndHour: FormControl<CalendarViewSettingFormRawValue['defaultEndHour']>;
  slotDurationMinutes: FormControl<CalendarViewSettingFormRawValue['slotDurationMinutes']>;
  colorProgramBooking: FormControl<CalendarViewSettingFormRawValue['colorProgramBooking']>;
  colorAnandKaraj: FormControl<CalendarViewSettingFormRawValue['colorAnandKaraj']>;
  colorRosterDuty: FormControl<CalendarViewSettingFormRawValue['colorRosterDuty']>;
  colorVolunteerDuty: FormControl<CalendarViewSettingFormRawValue['colorVolunteerDuty']>;
  colorPalkiDispatch: FormControl<CalendarViewSettingFormRawValue['colorPalkiDispatch']>;
  createdBy: FormControl<CalendarViewSettingFormRawValue['createdBy']>;
  createdDate: FormControl<CalendarViewSettingFormRawValue['createdDate']>;
};

export type CalendarViewSettingFormGroup = FormGroup<CalendarViewSettingFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CalendarViewSettingFormService {
  createCalendarViewSettingFormGroup(calendarViewSetting?: CalendarViewSettingFormGroupInput): CalendarViewSettingFormGroup {
    const calendarViewSettingRawValue = this.convertCalendarViewSettingToCalendarViewSettingRawValue({
      ...this.getFormDefaults(),
      ...(calendarViewSetting ?? { id: null }),
    });
    return new FormGroup<CalendarViewSettingFormGroupContent>({
      id: new FormControl(
        { value: calendarViewSettingRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      viewName: new FormControl(calendarViewSettingRawValue.viewName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      viewType: new FormControl(calendarViewSettingRawValue.viewType, {
        validators: [Validators.required],
      }),
      isDefault: new FormControl(calendarViewSettingRawValue.isDefault),
      showProgramBookings: new FormControl(calendarViewSettingRawValue.showProgramBookings),
      showAnandKarajBookings: new FormControl(calendarViewSettingRawValue.showAnandKarajBookings),
      showRosterDuties: new FormControl(calendarViewSettingRawValue.showRosterDuties),
      showVolunteerDuties: new FormControl(calendarViewSettingRawValue.showVolunteerDuties),
      showPalkiDispatch: new FormControl(calendarViewSettingRawValue.showPalkiDispatch),
      showCancelledEvents: new FormControl(calendarViewSettingRawValue.showCancelledEvents),
      defaultStartHour: new FormControl(calendarViewSettingRawValue.defaultStartHour, {
        validators: [Validators.min(0), Validators.max(23)],
      }),
      defaultEndHour: new FormControl(calendarViewSettingRawValue.defaultEndHour, {
        validators: [Validators.min(0), Validators.max(23)],
      }),
      slotDurationMinutes: new FormControl(calendarViewSettingRawValue.slotDurationMinutes, {
        validators: [Validators.min(5)],
      }),
      colorProgramBooking: new FormControl(calendarViewSettingRawValue.colorProgramBooking, {
        validators: [Validators.maxLength(30)],
      }),
      colorAnandKaraj: new FormControl(calendarViewSettingRawValue.colorAnandKaraj, {
        validators: [Validators.maxLength(30)],
      }),
      colorRosterDuty: new FormControl(calendarViewSettingRawValue.colorRosterDuty, {
        validators: [Validators.maxLength(30)],
      }),
      colorVolunteerDuty: new FormControl(calendarViewSettingRawValue.colorVolunteerDuty, {
        validators: [Validators.maxLength(30)],
      }),
      colorPalkiDispatch: new FormControl(calendarViewSettingRawValue.colorPalkiDispatch, {
        validators: [Validators.maxLength(30)],
      }),
      createdBy: new FormControl(calendarViewSettingRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      createdDate: new FormControl(calendarViewSettingRawValue.createdDate),
    });
  }

  getCalendarViewSetting(form: CalendarViewSettingFormGroup): ICalendarViewSetting | NewCalendarViewSetting {
    return this.convertCalendarViewSettingRawValueToCalendarViewSetting(
      form.getRawValue() as CalendarViewSettingFormRawValue | NewCalendarViewSettingFormRawValue,
    );
  }

  resetForm(form: CalendarViewSettingFormGroup, calendarViewSetting: CalendarViewSettingFormGroupInput): void {
    const calendarViewSettingRawValue = this.convertCalendarViewSettingToCalendarViewSettingRawValue({
      ...this.getFormDefaults(),
      ...calendarViewSetting,
    });
    form.reset({
      ...calendarViewSettingRawValue,
      id: { value: calendarViewSettingRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): CalendarViewSettingFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      isDefault: false,
      showProgramBookings: false,
      showAnandKarajBookings: false,
      showRosterDuties: false,
      showVolunteerDuties: false,
      showPalkiDispatch: false,
      showCancelledEvents: false,
      createdDate: currentTime,
    };
  }

  private convertCalendarViewSettingRawValueToCalendarViewSetting(
    rawCalendarViewSetting: CalendarViewSettingFormRawValue | NewCalendarViewSettingFormRawValue,
  ): ICalendarViewSetting | NewCalendarViewSetting {
    return {
      ...rawCalendarViewSetting,
      createdDate: dayjs(rawCalendarViewSetting.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertCalendarViewSettingToCalendarViewSettingRawValue(
    calendarViewSetting: ICalendarViewSetting | (Partial<NewCalendarViewSetting> & CalendarViewSettingFormDefaults),
  ): CalendarViewSettingFormRawValue | PartialWithRequiredKeyOf<NewCalendarViewSettingFormRawValue> {
    return {
      ...calendarViewSetting,
      createdDate: calendarViewSetting.createdDate ? calendarViewSetting.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
