import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ILocation, NewLocation } from '../location.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ILocation for edit and NewLocationFormGroupInput for create.
 */
type LocationFormGroupInput = ILocation | PartialWithRequiredKeyOf<NewLocation>;

type LocationFormDefaults = Pick<NewLocation, 'id' | 'active'>;

type LocationFormGroupContent = {
  id: FormControl<ILocation['id'] | NewLocation['id']>;
  category: FormControl<ILocation['category']>;
  name: FormControl<ILocation['name']>;
  address: FormControl<ILocation['address']>;
  active: FormControl<ILocation['active']>;
  notes: FormControl<ILocation['notes']>;
};

export type LocationFormGroup = FormGroup<LocationFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class LocationFormService {
  createLocationFormGroup(location?: LocationFormGroupInput): LocationFormGroup {
    const locationRawValue = {
      ...this.getFormDefaults(),
      ...(location ?? { id: null }),
    };
    return new FormGroup<LocationFormGroupContent>({
      id: new FormControl(
        { value: locationRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      category: new FormControl(locationRawValue.category, {
        validators: [Validators.required],
      }),
      name: new FormControl(locationRawValue.name, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      address: new FormControl(locationRawValue.address),
      active: new FormControl(locationRawValue.active),
      notes: new FormControl(locationRawValue.notes),
    });
  }

  getLocation(form: LocationFormGroup): ILocation | NewLocation {
    return form.getRawValue() as ILocation | NewLocation;
  }

  resetForm(form: LocationFormGroup, location: LocationFormGroupInput): void {
    const locationRawValue = { ...this.getFormDefaults(), ...location };
    form.reset({
      ...locationRawValue,
      id: { value: locationRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): LocationFormDefaults {
    return {
      id: null,
      active: false,
    };
  }
}
