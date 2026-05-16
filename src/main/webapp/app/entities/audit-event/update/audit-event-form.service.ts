import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IAuditEvent, NewAuditEvent } from '../audit-event.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAuditEvent for edit and NewAuditEventFormGroupInput for create.
 */
type AuditEventFormGroupInput = IAuditEvent | PartialWithRequiredKeyOf<NewAuditEvent>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAuditEvent | NewAuditEvent> = Omit<T, 'changedAt'> & {
  changedAt?: string | null;
};

type AuditEventFormRawValue = FormValueOf<IAuditEvent>;

type NewAuditEventFormRawValue = FormValueOf<NewAuditEvent>;

type AuditEventFormDefaults = Pick<NewAuditEvent, 'id' | 'changedAt'>;

type AuditEventFormGroupContent = {
  id: FormControl<AuditEventFormRawValue['id'] | NewAuditEvent['id']>;
  entityName: FormControl<AuditEventFormRawValue['entityName']>;
  entityId: FormControl<AuditEventFormRawValue['entityId']>;
  action: FormControl<AuditEventFormRawValue['action']>;
  oldValue: FormControl<AuditEventFormRawValue['oldValue']>;
  newValue: FormControl<AuditEventFormRawValue['newValue']>;
  changedBy: FormControl<AuditEventFormRawValue['changedBy']>;
  changedAt: FormControl<AuditEventFormRawValue['changedAt']>;
  ipAddress: FormControl<AuditEventFormRawValue['ipAddress']>;
  userAgent: FormControl<AuditEventFormRawValue['userAgent']>;
};

export type AuditEventFormGroup = FormGroup<AuditEventFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AuditEventFormService {
  createAuditEventFormGroup(auditEvent?: AuditEventFormGroupInput): AuditEventFormGroup {
    const auditEventRawValue = this.convertAuditEventToAuditEventRawValue({
      ...this.getFormDefaults(),
      ...(auditEvent ?? { id: null }),
    });
    return new FormGroup<AuditEventFormGroupContent>({
      id: new FormControl(
        { value: auditEventRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      entityName: new FormControl(auditEventRawValue.entityName, {
        validators: [Validators.required, Validators.maxLength(120)],
      }),
      entityId: new FormControl(auditEventRawValue.entityId, {
        validators: [Validators.maxLength(80)],
      }),
      action: new FormControl(auditEventRawValue.action, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      oldValue: new FormControl(auditEventRawValue.oldValue),
      newValue: new FormControl(auditEventRawValue.newValue),
      changedBy: new FormControl(auditEventRawValue.changedBy, {
        validators: [Validators.maxLength(100)],
      }),
      changedAt: new FormControl(auditEventRawValue.changedAt),
      ipAddress: new FormControl(auditEventRawValue.ipAddress, {
        validators: [Validators.maxLength(80)],
      }),
      userAgent: new FormControl(auditEventRawValue.userAgent, {
        validators: [Validators.maxLength(255)],
      }),
    });
  }

  getAuditEvent(form: AuditEventFormGroup): IAuditEvent | NewAuditEvent {
    return this.convertAuditEventRawValueToAuditEvent(form.getRawValue() as AuditEventFormRawValue | NewAuditEventFormRawValue);
  }

  resetForm(form: AuditEventFormGroup, auditEvent: AuditEventFormGroupInput): void {
    const auditEventRawValue = this.convertAuditEventToAuditEventRawValue({ ...this.getFormDefaults(), ...auditEvent });
    form.reset({
      ...auditEventRawValue,
      id: { value: auditEventRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AuditEventFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      changedAt: currentTime,
    };
  }

  private convertAuditEventRawValueToAuditEvent(
    rawAuditEvent: AuditEventFormRawValue | NewAuditEventFormRawValue,
  ): IAuditEvent | NewAuditEvent {
    return {
      ...rawAuditEvent,
      changedAt: dayjs(rawAuditEvent.changedAt, DATE_TIME_FORMAT),
    };
  }

  private convertAuditEventToAuditEventRawValue(
    auditEvent: IAuditEvent | (Partial<NewAuditEvent> & AuditEventFormDefaults),
  ): AuditEventFormRawValue | PartialWithRequiredKeyOf<NewAuditEventFormRawValue> {
    return {
      ...auditEvent,
      changedAt: auditEvent.changedAt ? auditEvent.changedAt.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
