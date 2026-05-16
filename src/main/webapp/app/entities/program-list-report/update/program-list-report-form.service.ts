import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IProgramListReport, NewProgramListReport } from '../program-list-report.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProgramListReport for edit and NewProgramListReportFormGroupInput for create.
 */
type ProgramListReportFormGroupInput = IProgramListReport | PartialWithRequiredKeyOf<NewProgramListReport>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IProgramListReport | NewProgramListReport> = Omit<T, 'generatedAt'> & {
  generatedAt?: string | null;
};

type ProgramListReportFormRawValue = FormValueOf<IProgramListReport>;

type NewProgramListReportFormRawValue = FormValueOf<NewProgramListReport>;

type ProgramListReportFormDefaults = Pick<NewProgramListReport, 'id' | 'generatedAt'>;

type ProgramListReportFormGroupContent = {
  id: FormControl<ProgramListReportFormRawValue['id'] | NewProgramListReport['id']>;
  reportName: FormControl<ProgramListReportFormRawValue['reportName']>;
  reportType: FormControl<ProgramListReportFormRawValue['reportType']>;
  periodStartDate: FormControl<ProgramListReportFormRawValue['periodStartDate']>;
  periodEndDate: FormControl<ProgramListReportFormRawValue['periodEndDate']>;
  generatedAt: FormControl<ProgramListReportFormRawValue['generatedAt']>;
  generatedBy: FormControl<ProgramListReportFormRawValue['generatedBy']>;
  exportFormat: FormControl<ProgramListReportFormRawValue['exportFormat']>;
  totalPrograms: FormControl<ProgramListReportFormRawValue['totalPrograms']>;
  totalAnandKaraj: FormControl<ProgramListReportFormRawValue['totalAnandKaraj']>;
  totalFuneral: FormControl<ProgramListReportFormRawValue['totalFuneral']>;
  totalAkhandPath: FormControl<ProgramListReportFormRawValue['totalAkhandPath']>;
  totalSehajPath: FormControl<ProgramListReportFormRawValue['totalSehajPath']>;
  includedCategories: FormControl<ProgramListReportFormRawValue['includedCategories']>;
  includedLocations: FormControl<ProgramListReportFormRawValue['includedLocations']>;
  includedGranthis: FormControl<ProgramListReportFormRawValue['includedGranthis']>;
  printableText: FormControl<ProgramListReportFormRawValue['printableText']>;
  reportData: FormControl<ProgramListReportFormRawValue['reportData']>;
  notes: FormControl<ProgramListReportFormRawValue['notes']>;
};

export type ProgramListReportFormGroup = FormGroup<ProgramListReportFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ProgramListReportFormService {
  createProgramListReportFormGroup(programListReport?: ProgramListReportFormGroupInput): ProgramListReportFormGroup {
    const programListReportRawValue = this.convertProgramListReportToProgramListReportRawValue({
      ...this.getFormDefaults(),
      ...(programListReport ?? { id: null }),
    });
    return new FormGroup<ProgramListReportFormGroupContent>({
      id: new FormControl(
        { value: programListReportRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      reportName: new FormControl(programListReportRawValue.reportName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      reportType: new FormControl(programListReportRawValue.reportType, {
        validators: [Validators.required],
      }),
      periodStartDate: new FormControl(programListReportRawValue.periodStartDate, {
        validators: [Validators.required],
      }),
      periodEndDate: new FormControl(programListReportRawValue.periodEndDate, {
        validators: [Validators.required],
      }),
      generatedAt: new FormControl(programListReportRawValue.generatedAt),
      generatedBy: new FormControl(programListReportRawValue.generatedBy, {
        validators: [Validators.maxLength(100)],
      }),
      exportFormat: new FormControl(programListReportRawValue.exportFormat),
      totalPrograms: new FormControl(programListReportRawValue.totalPrograms, {
        validators: [Validators.min(0)],
      }),
      totalAnandKaraj: new FormControl(programListReportRawValue.totalAnandKaraj, {
        validators: [Validators.min(0)],
      }),
      totalFuneral: new FormControl(programListReportRawValue.totalFuneral, {
        validators: [Validators.min(0)],
      }),
      totalAkhandPath: new FormControl(programListReportRawValue.totalAkhandPath, {
        validators: [Validators.min(0)],
      }),
      totalSehajPath: new FormControl(programListReportRawValue.totalSehajPath, {
        validators: [Validators.min(0)],
      }),
      includedCategories: new FormControl(programListReportRawValue.includedCategories, {
        validators: [Validators.maxLength(500)],
      }),
      includedLocations: new FormControl(programListReportRawValue.includedLocations, {
        validators: [Validators.maxLength(500)],
      }),
      includedGranthis: new FormControl(programListReportRawValue.includedGranthis, {
        validators: [Validators.maxLength(500)],
      }),
      printableText: new FormControl(programListReportRawValue.printableText),
      reportData: new FormControl(programListReportRawValue.reportData),
      notes: new FormControl(programListReportRawValue.notes),
    });
  }

  getProgramListReport(form: ProgramListReportFormGroup): IProgramListReport | NewProgramListReport {
    return this.convertProgramListReportRawValueToProgramListReport(
      form.getRawValue() as ProgramListReportFormRawValue | NewProgramListReportFormRawValue,
    );
  }

  resetForm(form: ProgramListReportFormGroup, programListReport: ProgramListReportFormGroupInput): void {
    const programListReportRawValue = this.convertProgramListReportToProgramListReportRawValue({
      ...this.getFormDefaults(),
      ...programListReport,
    });
    form.reset({
      ...programListReportRawValue,
      id: { value: programListReportRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): ProgramListReportFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      generatedAt: currentTime,
    };
  }

  private convertProgramListReportRawValueToProgramListReport(
    rawProgramListReport: ProgramListReportFormRawValue | NewProgramListReportFormRawValue,
  ): IProgramListReport | NewProgramListReport {
    return {
      ...rawProgramListReport,
      generatedAt: dayjs(rawProgramListReport.generatedAt, DATE_TIME_FORMAT),
    };
  }

  private convertProgramListReportToProgramListReportRawValue(
    programListReport: IProgramListReport | (Partial<NewProgramListReport> & ProgramListReportFormDefaults),
  ): ProgramListReportFormRawValue | PartialWithRequiredKeyOf<NewProgramListReportFormRawValue> {
    return {
      ...programListReport,
      generatedAt: programListReport.generatedAt ? programListReport.generatedAt.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
