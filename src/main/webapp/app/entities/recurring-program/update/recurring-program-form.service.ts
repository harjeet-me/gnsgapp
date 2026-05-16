import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IRecurringProgram, NewRecurringProgram } from '../recurring-program.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRecurringProgram for edit and NewRecurringProgramFormGroupInput for create.
 */
type RecurringProgramFormGroupInput = IRecurringProgram | PartialWithRequiredKeyOf<NewRecurringProgram>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRecurringProgram | NewRecurringProgram> = Omit<T, 'createdDate'> & {
  createdDate?: string | null;
};

type RecurringProgramFormRawValue = FormValueOf<IRecurringProgram>;

type NewRecurringProgramFormRawValue = FormValueOf<NewRecurringProgram>;

type RecurringProgramFormDefaults = Pick<NewRecurringProgram, 'id' | 'autoCreateBooking' | 'active' | 'createdDate'>;

type RecurringProgramFormGroupContent = {
  id: FormControl<RecurringProgramFormRawValue['id'] | NewRecurringProgram['id']>;
  name: FormControl<RecurringProgramFormRawValue['name']>;
  category: FormControl<RecurringProgramFormRawValue['category']>;
  frequency: FormControl<RecurringProgramFormRawValue['frequency']>;
  startDate: FormControl<RecurringProgramFormRawValue['startDate']>;
  endDate: FormControl<RecurringProgramFormRawValue['endDate']>;
  startTime: FormControl<RecurringProgramFormRawValue['startTime']>;
  endTime: FormControl<RecurringProgramFormRawValue['endTime']>;
  locationText: FormControl<RecurringProgramFormRawValue['locationText']>;
  autoCreateBooking: FormControl<RecurringProgramFormRawValue['autoCreateBooking']>;
  nextRunDate: FormControl<RecurringProgramFormRawValue['nextRunDate']>;
  active: FormControl<RecurringProgramFormRawValue['active']>;
  notes: FormControl<RecurringProgramFormRawValue['notes']>;
  extraData: FormControl<RecurringProgramFormRawValue['extraData']>;
  createdDate: FormControl<RecurringProgramFormRawValue['createdDate']>;
  createdBy: FormControl<RecurringProgramFormRawValue['createdBy']>;
  programDefinition: FormControl<RecurringProgramFormRawValue['programDefinition']>;
  location: FormControl<RecurringProgramFormRawValue['location']>;
};

export type RecurringProgramFormGroup = FormGroup<RecurringProgramFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecurringProgramFormService {
  createRecurringProgramFormGroup(recurringProgram?: RecurringProgramFormGroupInput): RecurringProgramFormGroup {
    const recurringProgramRawValue = this.convertRecurringProgramToRecurringProgramRawValue({
      ...this.getFormDefaults(),
      ...(recurringProgram ?? { id: null }),
    });
    return new FormGroup<RecurringProgramFormGroupContent>({
      id: new FormControl(
        { value: recurringProgramRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(recurringProgramRawValue.name, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      category: new FormControl(recurringProgramRawValue.category, {
        validators: [Validators.required],
      }),
      frequency: new FormControl(recurringProgramRawValue.frequency, {
        validators: [Validators.required],
      }),
      startDate: new FormControl(recurringProgramRawValue.startDate, {
        validators: [Validators.required],
      }),
      endDate: new FormControl(recurringProgramRawValue.endDate),
      startTime: new FormControl(recurringProgramRawValue.startTime, {
        validators: [Validators.maxLength(20)],
      }),
      endTime: new FormControl(recurringProgramRawValue.endTime, {
        validators: [Validators.maxLength(20)],
      }),
      locationText: new FormControl(recurringProgramRawValue.locationText, {
        validators: [Validators.maxLength(255)],
      }),
      autoCreateBooking: new FormControl(recurringProgramRawValue.autoCreateBooking),
      nextRunDate: new FormControl(recurringProgramRawValue.nextRunDate),
      active: new FormControl(recurringProgramRawValue.active),
      notes: new FormControl(recurringProgramRawValue.notes),
      extraData: new FormControl(recurringProgramRawValue.extraData),
      createdDate: new FormControl(recurringProgramRawValue.createdDate),
      createdBy: new FormControl(recurringProgramRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      programDefinition: new FormControl(recurringProgramRawValue.programDefinition),
      location: new FormControl(recurringProgramRawValue.location),
    });
  }

  getRecurringProgram(form: RecurringProgramFormGroup): IRecurringProgram | NewRecurringProgram {
    return this.convertRecurringProgramRawValueToRecurringProgram(
      form.getRawValue() as RecurringProgramFormRawValue | NewRecurringProgramFormRawValue,
    );
  }

  resetForm(form: RecurringProgramFormGroup, recurringProgram: RecurringProgramFormGroupInput): void {
    const recurringProgramRawValue = this.convertRecurringProgramToRecurringProgramRawValue({
      ...this.getFormDefaults(),
      ...recurringProgram,
    });
    form.reset({
      ...recurringProgramRawValue,
      id: { value: recurringProgramRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): RecurringProgramFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      autoCreateBooking: false,
      active: false,
      createdDate: currentTime,
    };
  }

  private convertRecurringProgramRawValueToRecurringProgram(
    rawRecurringProgram: RecurringProgramFormRawValue | NewRecurringProgramFormRawValue,
  ): IRecurringProgram | NewRecurringProgram {
    return {
      ...rawRecurringProgram,
      createdDate: dayjs(rawRecurringProgram.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertRecurringProgramToRecurringProgramRawValue(
    recurringProgram: IRecurringProgram | (Partial<NewRecurringProgram> & RecurringProgramFormDefaults),
  ): RecurringProgramFormRawValue | PartialWithRequiredKeyOf<NewRecurringProgramFormRawValue> {
    return {
      ...recurringProgram,
      createdDate: recurringProgram.createdDate ? recurringProgram.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
