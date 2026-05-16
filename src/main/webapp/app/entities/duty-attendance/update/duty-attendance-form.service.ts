import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IDutyAttendance, NewDutyAttendance } from '../duty-attendance.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDutyAttendance for edit and NewDutyAttendanceFormGroupInput for create.
 */
type DutyAttendanceFormGroupInput = IDutyAttendance | PartialWithRequiredKeyOf<NewDutyAttendance>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IDutyAttendance | NewDutyAttendance> = Omit<T, 'checkInTime' | 'checkOutTime' | 'createdDate'> & {
  checkInTime?: string | null;
  checkOutTime?: string | null;
  createdDate?: string | null;
};

type DutyAttendanceFormRawValue = FormValueOf<IDutyAttendance>;

type NewDutyAttendanceFormRawValue = FormValueOf<NewDutyAttendance>;

type DutyAttendanceFormDefaults = Pick<NewDutyAttendance, 'id' | 'checkInTime' | 'checkOutTime' | 'createdDate'>;

type DutyAttendanceFormGroupContent = {
  id: FormControl<DutyAttendanceFormRawValue['id'] | NewDutyAttendance['id']>;
  attendanceDate: FormControl<DutyAttendanceFormRawValue['attendanceDate']>;
  checkInTime: FormControl<DutyAttendanceFormRawValue['checkInTime']>;
  checkOutTime: FormControl<DutyAttendanceFormRawValue['checkOutTime']>;
  status: FormControl<DutyAttendanceFormRawValue['status']>;
  markedBy: FormControl<DutyAttendanceFormRawValue['markedBy']>;
  gpsLocation: FormControl<DutyAttendanceFormRawValue['gpsLocation']>;
  notes: FormControl<DutyAttendanceFormRawValue['notes']>;
  createdDate: FormControl<DutyAttendanceFormRawValue['createdDate']>;
  createdBy: FormControl<DutyAttendanceFormRawValue['createdBy']>;
  rosterDuty: FormControl<DutyAttendanceFormRawValue['rosterDuty']>;
  granthi: FormControl<DutyAttendanceFormRawValue['granthi']>;
};

export type DutyAttendanceFormGroup = FormGroup<DutyAttendanceFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DutyAttendanceFormService {
  createDutyAttendanceFormGroup(dutyAttendance?: DutyAttendanceFormGroupInput): DutyAttendanceFormGroup {
    const dutyAttendanceRawValue = this.convertDutyAttendanceToDutyAttendanceRawValue({
      ...this.getFormDefaults(),
      ...(dutyAttendance ?? { id: null }),
    });
    return new FormGroup<DutyAttendanceFormGroupContent>({
      id: new FormControl(
        { value: dutyAttendanceRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      attendanceDate: new FormControl(dutyAttendanceRawValue.attendanceDate, {
        validators: [Validators.required],
      }),
      checkInTime: new FormControl(dutyAttendanceRawValue.checkInTime),
      checkOutTime: new FormControl(dutyAttendanceRawValue.checkOutTime),
      status: new FormControl(dutyAttendanceRawValue.status, {
        validators: [Validators.required],
      }),
      markedBy: new FormControl(dutyAttendanceRawValue.markedBy, {
        validators: [Validators.maxLength(100)],
      }),
      gpsLocation: new FormControl(dutyAttendanceRawValue.gpsLocation, {
        validators: [Validators.maxLength(255)],
      }),
      notes: new FormControl(dutyAttendanceRawValue.notes),
      createdDate: new FormControl(dutyAttendanceRawValue.createdDate),
      createdBy: new FormControl(dutyAttendanceRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      rosterDuty: new FormControl(dutyAttendanceRawValue.rosterDuty),
      granthi: new FormControl(dutyAttendanceRawValue.granthi, {
        validators: [Validators.required],
      }),
    });
  }

  getDutyAttendance(form: DutyAttendanceFormGroup): IDutyAttendance | NewDutyAttendance {
    return this.convertDutyAttendanceRawValueToDutyAttendance(
      form.getRawValue() as DutyAttendanceFormRawValue | NewDutyAttendanceFormRawValue,
    );
  }

  resetForm(form: DutyAttendanceFormGroup, dutyAttendance: DutyAttendanceFormGroupInput): void {
    const dutyAttendanceRawValue = this.convertDutyAttendanceToDutyAttendanceRawValue({ ...this.getFormDefaults(), ...dutyAttendance });
    form.reset({
      ...dutyAttendanceRawValue,
      id: { value: dutyAttendanceRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): DutyAttendanceFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      checkInTime: currentTime,
      checkOutTime: currentTime,
      createdDate: currentTime,
    };
  }

  private convertDutyAttendanceRawValueToDutyAttendance(
    rawDutyAttendance: DutyAttendanceFormRawValue | NewDutyAttendanceFormRawValue,
  ): IDutyAttendance | NewDutyAttendance {
    return {
      ...rawDutyAttendance,
      checkInTime: dayjs(rawDutyAttendance.checkInTime, DATE_TIME_FORMAT),
      checkOutTime: dayjs(rawDutyAttendance.checkOutTime, DATE_TIME_FORMAT),
      createdDate: dayjs(rawDutyAttendance.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertDutyAttendanceToDutyAttendanceRawValue(
    dutyAttendance: IDutyAttendance | (Partial<NewDutyAttendance> & DutyAttendanceFormDefaults),
  ): DutyAttendanceFormRawValue | PartialWithRequiredKeyOf<NewDutyAttendanceFormRawValue> {
    return {
      ...dutyAttendance,
      checkInTime: dutyAttendance.checkInTime ? dutyAttendance.checkInTime.format(DATE_TIME_FORMAT) : undefined,
      checkOutTime: dutyAttendance.checkOutTime ? dutyAttendance.checkOutTime.format(DATE_TIME_FORMAT) : undefined,
      createdDate: dutyAttendance.createdDate ? dutyAttendance.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
