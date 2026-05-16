import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IMessageLog, NewMessageLog } from '../message-log.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMessageLog for edit and NewMessageLogFormGroupInput for create.
 */
type MessageLogFormGroupInput = IMessageLog | PartialWithRequiredKeyOf<NewMessageLog>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMessageLog | NewMessageLog> = Omit<T, 'sentAt' | 'createdDate'> & {
  sentAt?: string | null;
  createdDate?: string | null;
};

type MessageLogFormRawValue = FormValueOf<IMessageLog>;

type NewMessageLogFormRawValue = FormValueOf<NewMessageLog>;

type MessageLogFormDefaults = Pick<NewMessageLog, 'id' | 'sentAt' | 'createdDate'>;

type MessageLogFormGroupContent = {
  id: FormControl<MessageLogFormRawValue['id'] | NewMessageLog['id']>;
  referenceType: FormControl<MessageLogFormRawValue['referenceType']>;
  referenceNo: FormControl<MessageLogFormRawValue['referenceNo']>;
  channel: FormControl<MessageLogFormRawValue['channel']>;
  recipientName: FormControl<MessageLogFormRawValue['recipientName']>;
  recipientAddress: FormControl<MessageLogFormRawValue['recipientAddress']>;
  subject: FormControl<MessageLogFormRawValue['subject']>;
  message: FormControl<MessageLogFormRawValue['message']>;
  status: FormControl<MessageLogFormRawValue['status']>;
  sentAt: FormControl<MessageLogFormRawValue['sentAt']>;
  errorMessage: FormControl<MessageLogFormRawValue['errorMessage']>;
  createdDate: FormControl<MessageLogFormRawValue['createdDate']>;
  createdBy: FormControl<MessageLogFormRawValue['createdBy']>;
};

export type MessageLogFormGroup = FormGroup<MessageLogFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class MessageLogFormService {
  createMessageLogFormGroup(messageLog?: MessageLogFormGroupInput): MessageLogFormGroup {
    const messageLogRawValue = this.convertMessageLogToMessageLogRawValue({
      ...this.getFormDefaults(),
      ...(messageLog ?? { id: null }),
    });
    return new FormGroup<MessageLogFormGroupContent>({
      id: new FormControl(
        { value: messageLogRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      referenceType: new FormControl(messageLogRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(messageLogRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      channel: new FormControl(messageLogRawValue.channel, {
        validators: [Validators.required, Validators.maxLength(40)],
      }),
      recipientName: new FormControl(messageLogRawValue.recipientName, {
        validators: [Validators.maxLength(150)],
      }),
      recipientAddress: new FormControl(messageLogRawValue.recipientAddress, {
        validators: [Validators.maxLength(180)],
      }),
      subject: new FormControl(messageLogRawValue.subject, {
        validators: [Validators.maxLength(255)],
      }),
      message: new FormControl(messageLogRawValue.message),
      status: new FormControl(messageLogRawValue.status, {
        validators: [Validators.required, Validators.maxLength(40)],
      }),
      sentAt: new FormControl(messageLogRawValue.sentAt),
      errorMessage: new FormControl(messageLogRawValue.errorMessage),
      createdDate: new FormControl(messageLogRawValue.createdDate),
      createdBy: new FormControl(messageLogRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getMessageLog(form: MessageLogFormGroup): IMessageLog | NewMessageLog {
    return this.convertMessageLogRawValueToMessageLog(form.getRawValue() as MessageLogFormRawValue | NewMessageLogFormRawValue);
  }

  resetForm(form: MessageLogFormGroup, messageLog: MessageLogFormGroupInput): void {
    const messageLogRawValue = this.convertMessageLogToMessageLogRawValue({ ...this.getFormDefaults(), ...messageLog });
    form.reset({
      ...messageLogRawValue,
      id: { value: messageLogRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): MessageLogFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      sentAt: currentTime,
      createdDate: currentTime,
    };
  }

  private convertMessageLogRawValueToMessageLog(
    rawMessageLog: MessageLogFormRawValue | NewMessageLogFormRawValue,
  ): IMessageLog | NewMessageLog {
    return {
      ...rawMessageLog,
      sentAt: dayjs(rawMessageLog.sentAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawMessageLog.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertMessageLogToMessageLogRawValue(
    messageLog: IMessageLog | (Partial<NewMessageLog> & MessageLogFormDefaults),
  ): MessageLogFormRawValue | PartialWithRequiredKeyOf<NewMessageLogFormRawValue> {
    return {
      ...messageLog,
      sentAt: messageLog.sentAt ? messageLog.sentAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: messageLog.createdDate ? messageLog.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
