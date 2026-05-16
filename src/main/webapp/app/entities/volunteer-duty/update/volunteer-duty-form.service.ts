import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IVolunteerDuty, NewVolunteerDuty } from '../volunteer-duty.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IVolunteerDuty for edit and NewVolunteerDutyFormGroupInput for create.
 */
type VolunteerDutyFormGroupInput = IVolunteerDuty | PartialWithRequiredKeyOf<NewVolunteerDuty>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IVolunteerDuty | NewVolunteerDuty> = Omit<T, 'startTime' | 'endTime' | 'createdDate'> & {
  startTime?: string | null;
  endTime?: string | null;
  createdDate?: string | null;
};

type VolunteerDutyFormRawValue = FormValueOf<IVolunteerDuty>;

type NewVolunteerDutyFormRawValue = FormValueOf<NewVolunteerDuty>;

type VolunteerDutyFormDefaults = Pick<NewVolunteerDuty, 'id' | 'startTime' | 'endTime' | 'createdDate'>;

type VolunteerDutyFormGroupContent = {
  id: FormControl<VolunteerDutyFormRawValue['id'] | NewVolunteerDuty['id']>;
  dutyDate: FormControl<VolunteerDutyFormRawValue['dutyDate']>;
  startTime: FormControl<VolunteerDutyFormRawValue['startTime']>;
  endTime: FormControl<VolunteerDutyFormRawValue['endTime']>;
  volunteerName: FormControl<VolunteerDutyFormRawValue['volunteerName']>;
  phone: FormControl<VolunteerDutyFormRawValue['phone']>;
  email: FormControl<VolunteerDutyFormRawValue['email']>;
  dutyName: FormControl<VolunteerDutyFormRawValue['dutyName']>;
  dutyArea: FormControl<VolunteerDutyFormRawValue['dutyArea']>;
  status: FormControl<VolunteerDutyFormRawValue['status']>;
  notes: FormControl<VolunteerDutyFormRawValue['notes']>;
  createdDate: FormControl<VolunteerDutyFormRawValue['createdDate']>;
  createdBy: FormControl<VolunteerDutyFormRawValue['createdBy']>;
  booking: FormControl<VolunteerDutyFormRawValue['booking']>;
  anandKarajBooking: FormControl<VolunteerDutyFormRawValue['anandKarajBooking']>;
};

export type VolunteerDutyFormGroup = FormGroup<VolunteerDutyFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class VolunteerDutyFormService {
  createVolunteerDutyFormGroup(volunteerDuty?: VolunteerDutyFormGroupInput): VolunteerDutyFormGroup {
    const volunteerDutyRawValue = this.convertVolunteerDutyToVolunteerDutyRawValue({
      ...this.getFormDefaults(),
      ...(volunteerDuty ?? { id: null }),
    });
    return new FormGroup<VolunteerDutyFormGroupContent>({
      id: new FormControl(
        { value: volunteerDutyRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      dutyDate: new FormControl(volunteerDutyRawValue.dutyDate, {
        validators: [Validators.required],
      }),
      startTime: new FormControl(volunteerDutyRawValue.startTime),
      endTime: new FormControl(volunteerDutyRawValue.endTime),
      volunteerName: new FormControl(volunteerDutyRawValue.volunteerName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      phone: new FormControl(volunteerDutyRawValue.phone, {
        validators: [Validators.maxLength(30)],
      }),
      email: new FormControl(volunteerDutyRawValue.email, {
        validators: [Validators.maxLength(120)],
      }),
      dutyName: new FormControl(volunteerDutyRawValue.dutyName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      dutyArea: new FormControl(volunteerDutyRawValue.dutyArea, {
        validators: [Validators.maxLength(150)],
      }),
      status: new FormControl(volunteerDutyRawValue.status, {
        validators: [Validators.required],
      }),
      notes: new FormControl(volunteerDutyRawValue.notes),
      createdDate: new FormControl(volunteerDutyRawValue.createdDate),
      createdBy: new FormControl(volunteerDutyRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      booking: new FormControl(volunteerDutyRawValue.booking),
      anandKarajBooking: new FormControl(volunteerDutyRawValue.anandKarajBooking),
    });
  }

  getVolunteerDuty(form: VolunteerDutyFormGroup): IVolunteerDuty | NewVolunteerDuty {
    return this.convertVolunteerDutyRawValueToVolunteerDuty(form.getRawValue() as VolunteerDutyFormRawValue | NewVolunteerDutyFormRawValue);
  }

  resetForm(form: VolunteerDutyFormGroup, volunteerDuty: VolunteerDutyFormGroupInput): void {
    const volunteerDutyRawValue = this.convertVolunteerDutyToVolunteerDutyRawValue({ ...this.getFormDefaults(), ...volunteerDuty });
    form.reset({
      ...volunteerDutyRawValue,
      id: { value: volunteerDutyRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): VolunteerDutyFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      startTime: currentTime,
      endTime: currentTime,
      createdDate: currentTime,
    };
  }

  private convertVolunteerDutyRawValueToVolunteerDuty(
    rawVolunteerDuty: VolunteerDutyFormRawValue | NewVolunteerDutyFormRawValue,
  ): IVolunteerDuty | NewVolunteerDuty {
    return {
      ...rawVolunteerDuty,
      startTime: dayjs(rawVolunteerDuty.startTime, DATE_TIME_FORMAT),
      endTime: dayjs(rawVolunteerDuty.endTime, DATE_TIME_FORMAT),
      createdDate: dayjs(rawVolunteerDuty.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertVolunteerDutyToVolunteerDutyRawValue(
    volunteerDuty: IVolunteerDuty | (Partial<NewVolunteerDuty> & VolunteerDutyFormDefaults),
  ): VolunteerDutyFormRawValue | PartialWithRequiredKeyOf<NewVolunteerDutyFormRawValue> {
    return {
      ...volunteerDuty,
      startTime: volunteerDuty.startTime ? volunteerDuty.startTime.format(DATE_TIME_FORMAT) : undefined,
      endTime: volunteerDuty.endTime ? volunteerDuty.endTime.format(DATE_TIME_FORMAT) : undefined,
      createdDate: volunteerDuty.createdDate ? volunteerDuty.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
