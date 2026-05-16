import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IActivityLog, NewActivityLog } from '../activity-log.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IActivityLog for edit and NewActivityLogFormGroupInput for create.
 */
type ActivityLogFormGroupInput = IActivityLog | PartialWithRequiredKeyOf<NewActivityLog>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IActivityLog | NewActivityLog> = Omit<T, 'performedAt' | 'createdDate'> & {
  performedAt?: string | null;
  createdDate?: string | null;
};

type ActivityLogFormRawValue = FormValueOf<IActivityLog>;

type NewActivityLogFormRawValue = FormValueOf<NewActivityLog>;

type ActivityLogFormDefaults = Pick<NewActivityLog, 'id' | 'performedAt' | 'createdDate'>;

type ActivityLogFormGroupContent = {
  id: FormControl<ActivityLogFormRawValue['id'] | NewActivityLog['id']>;
  referenceType: FormControl<ActivityLogFormRawValue['referenceType']>;
  referenceNo: FormControl<ActivityLogFormRawValue['referenceNo']>;
  activityType: FormControl<ActivityLogFormRawValue['activityType']>;
  description: FormControl<ActivityLogFormRawValue['description']>;
  performedBy: FormControl<ActivityLogFormRawValue['performedBy']>;
  performedAt: FormControl<ActivityLogFormRawValue['performedAt']>;
  createdDate: FormControl<ActivityLogFormRawValue['createdDate']>;
};

export type ActivityLogFormGroup = FormGroup<ActivityLogFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ActivityLogFormService {
  createActivityLogFormGroup(activityLog?: ActivityLogFormGroupInput): ActivityLogFormGroup {
    const activityLogRawValue = this.convertActivityLogToActivityLogRawValue({
      ...this.getFormDefaults(),
      ...(activityLog ?? { id: null }),
    });
    return new FormGroup<ActivityLogFormGroupContent>({
      id: new FormControl(
        { value: activityLogRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      referenceType: new FormControl(activityLogRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(activityLogRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      activityType: new FormControl(activityLogRawValue.activityType, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      description: new FormControl(activityLogRawValue.description),
      performedBy: new FormControl(activityLogRawValue.performedBy, {
        validators: [Validators.maxLength(100)],
      }),
      performedAt: new FormControl(activityLogRawValue.performedAt),
      createdDate: new FormControl(activityLogRawValue.createdDate),
    });
  }

  getActivityLog(form: ActivityLogFormGroup): IActivityLog | NewActivityLog {
    return this.convertActivityLogRawValueToActivityLog(form.getRawValue() as ActivityLogFormRawValue | NewActivityLogFormRawValue);
  }

  resetForm(form: ActivityLogFormGroup, activityLog: ActivityLogFormGroupInput): void {
    const activityLogRawValue = this.convertActivityLogToActivityLogRawValue({ ...this.getFormDefaults(), ...activityLog });
    form.reset({
      ...activityLogRawValue,
      id: { value: activityLogRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): ActivityLogFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      performedAt: currentTime,
      createdDate: currentTime,
    };
  }

  private convertActivityLogRawValueToActivityLog(
    rawActivityLog: ActivityLogFormRawValue | NewActivityLogFormRawValue,
  ): IActivityLog | NewActivityLog {
    return {
      ...rawActivityLog,
      performedAt: dayjs(rawActivityLog.performedAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawActivityLog.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertActivityLogToActivityLogRawValue(
    activityLog: IActivityLog | (Partial<NewActivityLog> & ActivityLogFormDefaults),
  ): ActivityLogFormRawValue | PartialWithRequiredKeyOf<NewActivityLogFormRawValue> {
    return {
      ...activityLog,
      performedAt: activityLog.performedAt ? activityLog.performedAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: activityLog.createdDate ? activityLog.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
