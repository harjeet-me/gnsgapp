import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IAutomationJobLog, NewAutomationJobLog } from '../automation-job-log.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAutomationJobLog for edit and NewAutomationJobLogFormGroupInput for create.
 */
type AutomationJobLogFormGroupInput = IAutomationJobLog | PartialWithRequiredKeyOf<NewAutomationJobLog>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAutomationJobLog | NewAutomationJobLog> = Omit<T, 'startedAt' | 'finishedAt' | 'createdDate'> & {
  startedAt?: string | null;
  finishedAt?: string | null;
  createdDate?: string | null;
};

type AutomationJobLogFormRawValue = FormValueOf<IAutomationJobLog>;

type NewAutomationJobLogFormRawValue = FormValueOf<NewAutomationJobLog>;

type AutomationJobLogFormDefaults = Pick<NewAutomationJobLog, 'id' | 'startedAt' | 'finishedAt' | 'createdDate'>;

type AutomationJobLogFormGroupContent = {
  id: FormControl<AutomationJobLogFormRawValue['id'] | NewAutomationJobLog['id']>;
  jobName: FormControl<AutomationJobLogFormRawValue['jobName']>;
  jobType: FormControl<AutomationJobLogFormRawValue['jobType']>;
  referenceType: FormControl<AutomationJobLogFormRawValue['referenceType']>;
  referenceNo: FormControl<AutomationJobLogFormRawValue['referenceNo']>;
  status: FormControl<AutomationJobLogFormRawValue['status']>;
  startedAt: FormControl<AutomationJobLogFormRawValue['startedAt']>;
  finishedAt: FormControl<AutomationJobLogFormRawValue['finishedAt']>;
  recordsProcessed: FormControl<AutomationJobLogFormRawValue['recordsProcessed']>;
  successCount: FormControl<AutomationJobLogFormRawValue['successCount']>;
  failureCount: FormControl<AutomationJobLogFormRawValue['failureCount']>;
  errorMessage: FormControl<AutomationJobLogFormRawValue['errorMessage']>;
  extraData: FormControl<AutomationJobLogFormRawValue['extraData']>;
  createdDate: FormControl<AutomationJobLogFormRawValue['createdDate']>;
  createdBy: FormControl<AutomationJobLogFormRawValue['createdBy']>;
};

export type AutomationJobLogFormGroup = FormGroup<AutomationJobLogFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AutomationJobLogFormService {
  createAutomationJobLogFormGroup(automationJobLog?: AutomationJobLogFormGroupInput): AutomationJobLogFormGroup {
    const automationJobLogRawValue = this.convertAutomationJobLogToAutomationJobLogRawValue({
      ...this.getFormDefaults(),
      ...(automationJobLog ?? { id: null }),
    });
    return new FormGroup<AutomationJobLogFormGroupContent>({
      id: new FormControl(
        { value: automationJobLogRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      jobName: new FormControl(automationJobLogRawValue.jobName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      jobType: new FormControl(automationJobLogRawValue.jobType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceType: new FormControl(automationJobLogRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(automationJobLogRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      status: new FormControl(automationJobLogRawValue.status, {
        validators: [Validators.required],
      }),
      startedAt: new FormControl(automationJobLogRawValue.startedAt),
      finishedAt: new FormControl(automationJobLogRawValue.finishedAt),
      recordsProcessed: new FormControl(automationJobLogRawValue.recordsProcessed, {
        validators: [Validators.min(0)],
      }),
      successCount: new FormControl(automationJobLogRawValue.successCount, {
        validators: [Validators.min(0)],
      }),
      failureCount: new FormControl(automationJobLogRawValue.failureCount, {
        validators: [Validators.min(0)],
      }),
      errorMessage: new FormControl(automationJobLogRawValue.errorMessage),
      extraData: new FormControl(automationJobLogRawValue.extraData),
      createdDate: new FormControl(automationJobLogRawValue.createdDate),
      createdBy: new FormControl(automationJobLogRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getAutomationJobLog(form: AutomationJobLogFormGroup): IAutomationJobLog | NewAutomationJobLog {
    return this.convertAutomationJobLogRawValueToAutomationJobLog(
      form.getRawValue() as AutomationJobLogFormRawValue | NewAutomationJobLogFormRawValue,
    );
  }

  resetForm(form: AutomationJobLogFormGroup, automationJobLog: AutomationJobLogFormGroupInput): void {
    const automationJobLogRawValue = this.convertAutomationJobLogToAutomationJobLogRawValue({
      ...this.getFormDefaults(),
      ...automationJobLog,
    });
    form.reset({
      ...automationJobLogRawValue,
      id: { value: automationJobLogRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AutomationJobLogFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      startedAt: currentTime,
      finishedAt: currentTime,
      createdDate: currentTime,
    };
  }

  private convertAutomationJobLogRawValueToAutomationJobLog(
    rawAutomationJobLog: AutomationJobLogFormRawValue | NewAutomationJobLogFormRawValue,
  ): IAutomationJobLog | NewAutomationJobLog {
    return {
      ...rawAutomationJobLog,
      startedAt: dayjs(rawAutomationJobLog.startedAt, DATE_TIME_FORMAT),
      finishedAt: dayjs(rawAutomationJobLog.finishedAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawAutomationJobLog.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertAutomationJobLogToAutomationJobLogRawValue(
    automationJobLog: IAutomationJobLog | (Partial<NewAutomationJobLog> & AutomationJobLogFormDefaults),
  ): AutomationJobLogFormRawValue | PartialWithRequiredKeyOf<NewAutomationJobLogFormRawValue> {
    return {
      ...automationJobLog,
      startedAt: automationJobLog.startedAt ? automationJobLog.startedAt.format(DATE_TIME_FORMAT) : undefined,
      finishedAt: automationJobLog.finishedAt ? automationJobLog.finishedAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: automationJobLog.createdDate ? automationJobLog.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
