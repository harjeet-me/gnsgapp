import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IGranthiSingh, NewGranthiSingh } from '../granthi-singh.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IGranthiSingh for edit and NewGranthiSinghFormGroupInput for create.
 */
type GranthiSinghFormGroupInput = IGranthiSingh | PartialWithRequiredKeyOf<NewGranthiSingh>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IGranthiSingh | NewGranthiSingh> = Omit<T, 'createdDate' | 'lastModifiedDate'> & {
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type GranthiSinghFormRawValue = FormValueOf<IGranthiSingh>;

type NewGranthiSinghFormRawValue = FormValueOf<NewGranthiSingh>;

type GranthiSinghFormDefaults = Pick<NewGranthiSingh, 'id' | 'createdDate' | 'lastModifiedDate'>;

type GranthiSinghFormGroupContent = {
  id: FormControl<GranthiSinghFormRawValue['id'] | NewGranthiSingh['id']>;
  granthiType: FormControl<GranthiSinghFormRawValue['granthiType']>;
  employeeNo: FormControl<GranthiSinghFormRawValue['employeeNo']>;
  fullName: FormControl<GranthiSinghFormRawValue['fullName']>;
  displayName: FormControl<GranthiSinghFormRawValue['displayName']>;
  phone: FormControl<GranthiSinghFormRawValue['phone']>;
  email: FormControl<GranthiSinghFormRawValue['email']>;
  emergencyContactName: FormControl<GranthiSinghFormRawValue['emergencyContactName']>;
  emergencyContactPhone: FormControl<GranthiSinghFormRawValue['emergencyContactPhone']>;
  address: FormControl<GranthiSinghFormRawValue['address']>;
  skills: FormControl<GranthiSinghFormRawValue['skills']>;
  defaultHourlyRate: FormControl<GranthiSinghFormRawValue['defaultHourlyRate']>;
  defaultProgramRate: FormControl<GranthiSinghFormRawValue['defaultProgramRate']>;
  paymentMethod: FormControl<GranthiSinghFormRawValue['paymentMethod']>;
  bankOrPaymentNote: FormControl<GranthiSinghFormRawValue['bankOrPaymentNote']>;
  notes: FormControl<GranthiSinghFormRawValue['notes']>;
  status: FormControl<GranthiSinghFormRawValue['status']>;
  createdDate: FormControl<GranthiSinghFormRawValue['createdDate']>;
  createdBy: FormControl<GranthiSinghFormRawValue['createdBy']>;
  lastModifiedDate: FormControl<GranthiSinghFormRawValue['lastModifiedDate']>;
  lastModifiedBy: FormControl<GranthiSinghFormRawValue['lastModifiedBy']>;
};

export type GranthiSinghFormGroup = FormGroup<GranthiSinghFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class GranthiSinghFormService {
  createGranthiSinghFormGroup(granthiSingh?: GranthiSinghFormGroupInput): GranthiSinghFormGroup {
    const granthiSinghRawValue = this.convertGranthiSinghToGranthiSinghRawValue({
      ...this.getFormDefaults(),
      ...(granthiSingh ?? { id: null }),
    });
    return new FormGroup<GranthiSinghFormGroupContent>({
      id: new FormControl(
        { value: granthiSinghRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      granthiType: new FormControl(granthiSinghRawValue.granthiType, {
        validators: [Validators.required],
      }),
      employeeNo: new FormControl(granthiSinghRawValue.employeeNo, {
        validators: [Validators.maxLength(80)],
      }),
      fullName: new FormControl(granthiSinghRawValue.fullName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      displayName: new FormControl(granthiSinghRawValue.displayName, {
        validators: [Validators.maxLength(100)],
      }),
      phone: new FormControl(granthiSinghRawValue.phone, {
        validators: [Validators.maxLength(30)],
      }),
      email: new FormControl(granthiSinghRawValue.email, {
        validators: [Validators.maxLength(120)],
      }),
      emergencyContactName: new FormControl(granthiSinghRawValue.emergencyContactName, {
        validators: [Validators.maxLength(150)],
      }),
      emergencyContactPhone: new FormControl(granthiSinghRawValue.emergencyContactPhone, {
        validators: [Validators.maxLength(30)],
      }),
      address: new FormControl(granthiSinghRawValue.address),
      skills: new FormControl(granthiSinghRawValue.skills),
      defaultHourlyRate: new FormControl(granthiSinghRawValue.defaultHourlyRate, {
        validators: [Validators.min(0)],
      }),
      defaultProgramRate: new FormControl(granthiSinghRawValue.defaultProgramRate, {
        validators: [Validators.min(0)],
      }),
      paymentMethod: new FormControl(granthiSinghRawValue.paymentMethod, {
        validators: [Validators.maxLength(80)],
      }),
      bankOrPaymentNote: new FormControl(granthiSinghRawValue.bankOrPaymentNote, {
        validators: [Validators.maxLength(255)],
      }),
      notes: new FormControl(granthiSinghRawValue.notes),
      status: new FormControl(granthiSinghRawValue.status, {
        validators: [Validators.required],
      }),
      createdDate: new FormControl(granthiSinghRawValue.createdDate),
      createdBy: new FormControl(granthiSinghRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      lastModifiedDate: new FormControl(granthiSinghRawValue.lastModifiedDate),
      lastModifiedBy: new FormControl(granthiSinghRawValue.lastModifiedBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getGranthiSingh(form: GranthiSinghFormGroup): IGranthiSingh | NewGranthiSingh {
    return this.convertGranthiSinghRawValueToGranthiSingh(form.getRawValue() as GranthiSinghFormRawValue | NewGranthiSinghFormRawValue);
  }

  resetForm(form: GranthiSinghFormGroup, granthiSingh: GranthiSinghFormGroupInput): void {
    const granthiSinghRawValue = this.convertGranthiSinghToGranthiSinghRawValue({ ...this.getFormDefaults(), ...granthiSingh });
    form.reset({
      ...granthiSinghRawValue,
      id: { value: granthiSinghRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): GranthiSinghFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      createdDate: currentTime,
      lastModifiedDate: currentTime,
    };
  }

  private convertGranthiSinghRawValueToGranthiSingh(
    rawGranthiSingh: GranthiSinghFormRawValue | NewGranthiSinghFormRawValue,
  ): IGranthiSingh | NewGranthiSingh {
    return {
      ...rawGranthiSingh,
      createdDate: dayjs(rawGranthiSingh.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawGranthiSingh.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertGranthiSinghToGranthiSinghRawValue(
    granthiSingh: IGranthiSingh | (Partial<NewGranthiSingh> & GranthiSinghFormDefaults),
  ): GranthiSinghFormRawValue | PartialWithRequiredKeyOf<NewGranthiSinghFormRawValue> {
    return {
      ...granthiSingh,
      createdDate: granthiSingh.createdDate ? granthiSingh.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: granthiSingh.lastModifiedDate ? granthiSingh.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
