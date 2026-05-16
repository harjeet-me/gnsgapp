import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IReportSnapshot, NewReportSnapshot } from '../report-snapshot.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IReportSnapshot for edit and NewReportSnapshotFormGroupInput for create.
 */
type ReportSnapshotFormGroupInput = IReportSnapshot | PartialWithRequiredKeyOf<NewReportSnapshot>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IReportSnapshot | NewReportSnapshot> = Omit<T, 'generatedAt'> & {
  generatedAt?: string | null;
};

type ReportSnapshotFormRawValue = FormValueOf<IReportSnapshot>;

type NewReportSnapshotFormRawValue = FormValueOf<NewReportSnapshot>;

type ReportSnapshotFormDefaults = Pick<NewReportSnapshot, 'id' | 'generatedAt'>;

type ReportSnapshotFormGroupContent = {
  id: FormControl<ReportSnapshotFormRawValue['id'] | NewReportSnapshot['id']>;
  reportType: FormControl<ReportSnapshotFormRawValue['reportType']>;
  reportName: FormControl<ReportSnapshotFormRawValue['reportName']>;
  periodStartDate: FormControl<ReportSnapshotFormRawValue['periodStartDate']>;
  periodEndDate: FormControl<ReportSnapshotFormRawValue['periodEndDate']>;
  generatedFor: FormControl<ReportSnapshotFormRawValue['generatedFor']>;
  exportFormat: FormControl<ReportSnapshotFormRawValue['exportFormat']>;
  totalBookings: FormControl<ReportSnapshotFormRawValue['totalBookings']>;
  totalDuties: FormControl<ReportSnapshotFormRawValue['totalDuties']>;
  totalCompletedDuties: FormControl<ReportSnapshotFormRawValue['totalCompletedDuties']>;
  totalDeclinedDuties: FormControl<ReportSnapshotFormRawValue['totalDeclinedDuties']>;
  totalAbsentDuties: FormControl<ReportSnapshotFormRawValue['totalAbsentDuties']>;
  totalPaymentAmount: FormControl<ReportSnapshotFormRawValue['totalPaymentAmount']>;
  generatedAt: FormControl<ReportSnapshotFormRawValue['generatedAt']>;
  generatedBy: FormControl<ReportSnapshotFormRawValue['generatedBy']>;
  reportData: FormControl<ReportSnapshotFormRawValue['reportData']>;
  notes: FormControl<ReportSnapshotFormRawValue['notes']>;
};

export type ReportSnapshotFormGroup = FormGroup<ReportSnapshotFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ReportSnapshotFormService {
  createReportSnapshotFormGroup(reportSnapshot?: ReportSnapshotFormGroupInput): ReportSnapshotFormGroup {
    const reportSnapshotRawValue = this.convertReportSnapshotToReportSnapshotRawValue({
      ...this.getFormDefaults(),
      ...(reportSnapshot ?? { id: null }),
    });
    return new FormGroup<ReportSnapshotFormGroupContent>({
      id: new FormControl(
        { value: reportSnapshotRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      reportType: new FormControl(reportSnapshotRawValue.reportType, {
        validators: [Validators.required],
      }),
      reportName: new FormControl(reportSnapshotRawValue.reportName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      periodStartDate: new FormControl(reportSnapshotRawValue.periodStartDate),
      periodEndDate: new FormControl(reportSnapshotRawValue.periodEndDate),
      generatedFor: new FormControl(reportSnapshotRawValue.generatedFor, {
        validators: [Validators.maxLength(100)],
      }),
      exportFormat: new FormControl(reportSnapshotRawValue.exportFormat),
      totalBookings: new FormControl(reportSnapshotRawValue.totalBookings, {
        validators: [Validators.min(0)],
      }),
      totalDuties: new FormControl(reportSnapshotRawValue.totalDuties, {
        validators: [Validators.min(0)],
      }),
      totalCompletedDuties: new FormControl(reportSnapshotRawValue.totalCompletedDuties, {
        validators: [Validators.min(0)],
      }),
      totalDeclinedDuties: new FormControl(reportSnapshotRawValue.totalDeclinedDuties, {
        validators: [Validators.min(0)],
      }),
      totalAbsentDuties: new FormControl(reportSnapshotRawValue.totalAbsentDuties, {
        validators: [Validators.min(0)],
      }),
      totalPaymentAmount: new FormControl(reportSnapshotRawValue.totalPaymentAmount, {
        validators: [Validators.min(0)],
      }),
      generatedAt: new FormControl(reportSnapshotRawValue.generatedAt),
      generatedBy: new FormControl(reportSnapshotRawValue.generatedBy, {
        validators: [Validators.maxLength(100)],
      }),
      reportData: new FormControl(reportSnapshotRawValue.reportData),
      notes: new FormControl(reportSnapshotRawValue.notes),
    });
  }

  getReportSnapshot(form: ReportSnapshotFormGroup): IReportSnapshot | NewReportSnapshot {
    return this.convertReportSnapshotRawValueToReportSnapshot(
      form.getRawValue() as ReportSnapshotFormRawValue | NewReportSnapshotFormRawValue,
    );
  }

  resetForm(form: ReportSnapshotFormGroup, reportSnapshot: ReportSnapshotFormGroupInput): void {
    const reportSnapshotRawValue = this.convertReportSnapshotToReportSnapshotRawValue({ ...this.getFormDefaults(), ...reportSnapshot });
    form.reset({
      ...reportSnapshotRawValue,
      id: { value: reportSnapshotRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): ReportSnapshotFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      generatedAt: currentTime,
    };
  }

  private convertReportSnapshotRawValueToReportSnapshot(
    rawReportSnapshot: ReportSnapshotFormRawValue | NewReportSnapshotFormRawValue,
  ): IReportSnapshot | NewReportSnapshot {
    return {
      ...rawReportSnapshot,
      generatedAt: dayjs(rawReportSnapshot.generatedAt, DATE_TIME_FORMAT),
    };
  }

  private convertReportSnapshotToReportSnapshotRawValue(
    reportSnapshot: IReportSnapshot | (Partial<NewReportSnapshot> & ReportSnapshotFormDefaults),
  ): ReportSnapshotFormRawValue | PartialWithRequiredKeyOf<NewReportSnapshotFormRawValue> {
    return {
      ...reportSnapshot,
      generatedAt: reportSnapshot.generatedAt ? reportSnapshot.generatedAt.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
