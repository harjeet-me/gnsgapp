import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IGranthiPortalPreference, NewGranthiPortalPreference } from '../granthi-portal-preference.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IGranthiPortalPreference for edit and NewGranthiPortalPreferenceFormGroupInput for create.
 */
type GranthiPortalPreferenceFormGroupInput = IGranthiPortalPreference | PartialWithRequiredKeyOf<NewGranthiPortalPreference>;

type GranthiPortalPreferenceFormDefaults = Pick<
  NewGranthiPortalPreference,
  'id' | 'allowEmailNotification' | 'allowSmsNotification' | 'allowWhatsappNotification' | 'showUpcomingPayments'
>;

type GranthiPortalPreferenceFormGroupContent = {
  id: FormControl<IGranthiPortalPreference['id'] | NewGranthiPortalPreference['id']>;
  loginEmail: FormControl<IGranthiPortalPreference['loginEmail']>;
  allowEmailNotification: FormControl<IGranthiPortalPreference['allowEmailNotification']>;
  allowSmsNotification: FormControl<IGranthiPortalPreference['allowSmsNotification']>;
  allowWhatsappNotification: FormControl<IGranthiPortalPreference['allowWhatsappNotification']>;
  showUpcomingPayments: FormControl<IGranthiPortalPreference['showUpcomingPayments']>;
  notes: FormControl<IGranthiPortalPreference['notes']>;
  granthi: FormControl<IGranthiPortalPreference['granthi']>;
};

export type GranthiPortalPreferenceFormGroup = FormGroup<GranthiPortalPreferenceFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class GranthiPortalPreferenceFormService {
  createGranthiPortalPreferenceFormGroup(
    granthiPortalPreference?: GranthiPortalPreferenceFormGroupInput,
  ): GranthiPortalPreferenceFormGroup {
    const granthiPortalPreferenceRawValue = {
      ...this.getFormDefaults(),
      ...(granthiPortalPreference ?? { id: null }),
    };
    return new FormGroup<GranthiPortalPreferenceFormGroupContent>({
      id: new FormControl(
        { value: granthiPortalPreferenceRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      loginEmail: new FormControl(granthiPortalPreferenceRawValue.loginEmail, {
        validators: [Validators.maxLength(120)],
      }),
      allowEmailNotification: new FormControl(granthiPortalPreferenceRawValue.allowEmailNotification),
      allowSmsNotification: new FormControl(granthiPortalPreferenceRawValue.allowSmsNotification),
      allowWhatsappNotification: new FormControl(granthiPortalPreferenceRawValue.allowWhatsappNotification),
      showUpcomingPayments: new FormControl(granthiPortalPreferenceRawValue.showUpcomingPayments),
      notes: new FormControl(granthiPortalPreferenceRawValue.notes),
      granthi: new FormControl(granthiPortalPreferenceRawValue.granthi, {
        validators: [Validators.required],
      }),
    });
  }

  getGranthiPortalPreference(form: GranthiPortalPreferenceFormGroup): IGranthiPortalPreference | NewGranthiPortalPreference {
    return form.getRawValue() as IGranthiPortalPreference | NewGranthiPortalPreference;
  }

  resetForm(form: GranthiPortalPreferenceFormGroup, granthiPortalPreference: GranthiPortalPreferenceFormGroupInput): void {
    const granthiPortalPreferenceRawValue = { ...this.getFormDefaults(), ...granthiPortalPreference };
    form.reset({
      ...granthiPortalPreferenceRawValue,
      id: { value: granthiPortalPreferenceRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): GranthiPortalPreferenceFormDefaults {
    return {
      id: null,
      allowEmailNotification: false,
      allowSmsNotification: false,
      allowWhatsappNotification: false,
      showUpcomingPayments: false,
    };
  }
}
