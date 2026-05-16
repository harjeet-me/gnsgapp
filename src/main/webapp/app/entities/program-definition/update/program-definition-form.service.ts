import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IProgramDefinition, NewProgramDefinition } from '../program-definition.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProgramDefinition for edit and NewProgramDefinitionFormGroupInput for create.
 */
type ProgramDefinitionFormGroupInput = IProgramDefinition | PartialWithRequiredKeyOf<NewProgramDefinition>;

type ProgramDefinitionFormDefaults = Pick<NewProgramDefinition, 'id' | 'active'>;

type ProgramDefinitionFormGroupContent = {
  id: FormControl<IProgramDefinition['id'] | NewProgramDefinition['id']>;
  category: FormControl<IProgramDefinition['category']>;
  nameEnglish: FormControl<IProgramDefinition['nameEnglish']>;
  namePunjabi: FormControl<IProgramDefinition['namePunjabi']>;
  defaultDurationMinutes: FormControl<IProgramDefinition['defaultDurationMinutes']>;
  defaultRate: FormControl<IProgramDefinition['defaultRate']>;
  active: FormControl<IProgramDefinition['active']>;
  notes: FormControl<IProgramDefinition['notes']>;
};

export type ProgramDefinitionFormGroup = FormGroup<ProgramDefinitionFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ProgramDefinitionFormService {
  createProgramDefinitionFormGroup(programDefinition?: ProgramDefinitionFormGroupInput): ProgramDefinitionFormGroup {
    const programDefinitionRawValue = {
      ...this.getFormDefaults(),
      ...(programDefinition ?? { id: null }),
    };
    return new FormGroup<ProgramDefinitionFormGroupContent>({
      id: new FormControl(
        { value: programDefinitionRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      category: new FormControl(programDefinitionRawValue.category, {
        validators: [Validators.required],
      }),
      nameEnglish: new FormControl(programDefinitionRawValue.nameEnglish, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      namePunjabi: new FormControl(programDefinitionRawValue.namePunjabi, {
        validators: [Validators.maxLength(150)],
      }),
      defaultDurationMinutes: new FormControl(programDefinitionRawValue.defaultDurationMinutes),
      defaultRate: new FormControl(programDefinitionRawValue.defaultRate, {
        validators: [Validators.min(0)],
      }),
      active: new FormControl(programDefinitionRawValue.active),
      notes: new FormControl(programDefinitionRawValue.notes),
    });
  }

  getProgramDefinition(form: ProgramDefinitionFormGroup): IProgramDefinition | NewProgramDefinition {
    return form.getRawValue() as IProgramDefinition | NewProgramDefinition;
  }

  resetForm(form: ProgramDefinitionFormGroup, programDefinition: ProgramDefinitionFormGroupInput): void {
    const programDefinitionRawValue = { ...this.getFormDefaults(), ...programDefinition };
    form.reset({
      ...programDefinitionRawValue,
      id: { value: programDefinitionRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): ProgramDefinitionFormDefaults {
    return {
      id: null,
      active: false,
    };
  }
}
