import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { INotificationTemplate, NewNotificationTemplate } from '../notification-template.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts INotificationTemplate for edit and NewNotificationTemplateFormGroupInput for create.
 */
type NotificationTemplateFormGroupInput = INotificationTemplate | PartialWithRequiredKeyOf<NewNotificationTemplate>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends INotificationTemplate | NewNotificationTemplate> = Omit<T, 'createdDate'> & {
  createdDate?: string | null;
};

type NotificationTemplateFormRawValue = FormValueOf<INotificationTemplate>;

type NewNotificationTemplateFormRawValue = FormValueOf<NewNotificationTemplate>;

type NotificationTemplateFormDefaults = Pick<NewNotificationTemplate, 'id' | 'active' | 'createdDate'>;

type NotificationTemplateFormGroupContent = {
  id: FormControl<NotificationTemplateFormRawValue['id'] | NewNotificationTemplate['id']>;
  templateCode: FormControl<NotificationTemplateFormRawValue['templateCode']>;
  templateName: FormControl<NotificationTemplateFormRawValue['templateName']>;
  channel: FormControl<NotificationTemplateFormRawValue['channel']>;
  subjectTemplate: FormControl<NotificationTemplateFormRawValue['subjectTemplate']>;
  bodyTemplate: FormControl<NotificationTemplateFormRawValue['bodyTemplate']>;
  language: FormControl<NotificationTemplateFormRawValue['language']>;
  active: FormControl<NotificationTemplateFormRawValue['active']>;
  notes: FormControl<NotificationTemplateFormRawValue['notes']>;
  createdDate: FormControl<NotificationTemplateFormRawValue['createdDate']>;
  createdBy: FormControl<NotificationTemplateFormRawValue['createdBy']>;
};

export type NotificationTemplateFormGroup = FormGroup<NotificationTemplateFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class NotificationTemplateFormService {
  createNotificationTemplateFormGroup(notificationTemplate?: NotificationTemplateFormGroupInput): NotificationTemplateFormGroup {
    const notificationTemplateRawValue = this.convertNotificationTemplateToNotificationTemplateRawValue({
      ...this.getFormDefaults(),
      ...(notificationTemplate ?? { id: null }),
    });
    return new FormGroup<NotificationTemplateFormGroupContent>({
      id: new FormControl(
        { value: notificationTemplateRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      templateCode: new FormControl(notificationTemplateRawValue.templateCode, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      templateName: new FormControl(notificationTemplateRawValue.templateName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      channel: new FormControl(notificationTemplateRawValue.channel, {
        validators: [Validators.required, Validators.maxLength(40)],
      }),
      subjectTemplate: new FormControl(notificationTemplateRawValue.subjectTemplate, {
        validators: [Validators.maxLength(255)],
      }),
      bodyTemplate: new FormControl(notificationTemplateRawValue.bodyTemplate, {
        validators: [Validators.required],
      }),
      language: new FormControl(notificationTemplateRawValue.language, {
        validators: [Validators.maxLength(20)],
      }),
      active: new FormControl(notificationTemplateRawValue.active),
      notes: new FormControl(notificationTemplateRawValue.notes),
      createdDate: new FormControl(notificationTemplateRawValue.createdDate),
      createdBy: new FormControl(notificationTemplateRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getNotificationTemplate(form: NotificationTemplateFormGroup): INotificationTemplate | NewNotificationTemplate {
    return this.convertNotificationTemplateRawValueToNotificationTemplate(
      form.getRawValue() as NotificationTemplateFormRawValue | NewNotificationTemplateFormRawValue,
    );
  }

  resetForm(form: NotificationTemplateFormGroup, notificationTemplate: NotificationTemplateFormGroupInput): void {
    const notificationTemplateRawValue = this.convertNotificationTemplateToNotificationTemplateRawValue({
      ...this.getFormDefaults(),
      ...notificationTemplate,
    });
    form.reset({
      ...notificationTemplateRawValue,
      id: { value: notificationTemplateRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): NotificationTemplateFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      active: false,
      createdDate: currentTime,
    };
  }

  private convertNotificationTemplateRawValueToNotificationTemplate(
    rawNotificationTemplate: NotificationTemplateFormRawValue | NewNotificationTemplateFormRawValue,
  ): INotificationTemplate | NewNotificationTemplate {
    return {
      ...rawNotificationTemplate,
      createdDate: dayjs(rawNotificationTemplate.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertNotificationTemplateToNotificationTemplateRawValue(
    notificationTemplate: INotificationTemplate | (Partial<NewNotificationTemplate> & NotificationTemplateFormDefaults),
  ): NotificationTemplateFormRawValue | PartialWithRequiredKeyOf<NewNotificationTemplateFormRawValue> {
    return {
      ...notificationTemplate,
      createdDate: notificationTemplate.createdDate ? notificationTemplate.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
