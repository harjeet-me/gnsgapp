import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IAnnouncement, NewAnnouncement } from '../announcement.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAnnouncement for edit and NewAnnouncementFormGroupInput for create.
 */
type AnnouncementFormGroupInput = IAnnouncement | PartialWithRequiredKeyOf<NewAnnouncement>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAnnouncement | NewAnnouncement> = Omit<T, 'publishAt' | 'expireAt' | 'createdDate'> & {
  publishAt?: string | null;
  expireAt?: string | null;
  createdDate?: string | null;
};

type AnnouncementFormRawValue = FormValueOf<IAnnouncement>;

type NewAnnouncementFormRawValue = FormValueOf<NewAnnouncement>;

type AnnouncementFormDefaults = Pick<NewAnnouncement, 'id' | 'publishAt' | 'expireAt' | 'createdDate'>;

type AnnouncementFormGroupContent = {
  id: FormControl<AnnouncementFormRawValue['id'] | NewAnnouncement['id']>;
  title: FormControl<AnnouncementFormRawValue['title']>;
  language: FormControl<AnnouncementFormRawValue['language']>;
  announcementDate: FormControl<AnnouncementFormRawValue['announcementDate']>;
  publishAt: FormControl<AnnouncementFormRawValue['publishAt']>;
  expireAt: FormControl<AnnouncementFormRawValue['expireAt']>;
  channel: FormControl<AnnouncementFormRawValue['channel']>;
  status: FormControl<AnnouncementFormRawValue['status']>;
  message: FormControl<AnnouncementFormRawValue['message']>;
  referenceType: FormControl<AnnouncementFormRawValue['referenceType']>;
  referenceNo: FormControl<AnnouncementFormRawValue['referenceNo']>;
  createdDate: FormControl<AnnouncementFormRawValue['createdDate']>;
  createdBy: FormControl<AnnouncementFormRawValue['createdBy']>;
};

export type AnnouncementFormGroup = FormGroup<AnnouncementFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AnnouncementFormService {
  createAnnouncementFormGroup(announcement?: AnnouncementFormGroupInput): AnnouncementFormGroup {
    const announcementRawValue = this.convertAnnouncementToAnnouncementRawValue({
      ...this.getFormDefaults(),
      ...(announcement ?? { id: null }),
    });
    return new FormGroup<AnnouncementFormGroupContent>({
      id: new FormControl(
        { value: announcementRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      title: new FormControl(announcementRawValue.title, {
        validators: [Validators.required, Validators.maxLength(180)],
      }),
      language: new FormControl(announcementRawValue.language, {
        validators: [Validators.maxLength(20)],
      }),
      announcementDate: new FormControl(announcementRawValue.announcementDate),
      publishAt: new FormControl(announcementRawValue.publishAt),
      expireAt: new FormControl(announcementRawValue.expireAt),
      channel: new FormControl(announcementRawValue.channel, {
        validators: [Validators.maxLength(120)],
      }),
      status: new FormControl(announcementRawValue.status, {
        validators: [Validators.required],
      }),
      message: new FormControl(announcementRawValue.message, {
        validators: [Validators.required],
      }),
      referenceType: new FormControl(announcementRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(announcementRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      createdDate: new FormControl(announcementRawValue.createdDate),
      createdBy: new FormControl(announcementRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getAnnouncement(form: AnnouncementFormGroup): IAnnouncement | NewAnnouncement {
    return this.convertAnnouncementRawValueToAnnouncement(form.getRawValue() as AnnouncementFormRawValue | NewAnnouncementFormRawValue);
  }

  resetForm(form: AnnouncementFormGroup, announcement: AnnouncementFormGroupInput): void {
    const announcementRawValue = this.convertAnnouncementToAnnouncementRawValue({ ...this.getFormDefaults(), ...announcement });
    form.reset({
      ...announcementRawValue,
      id: { value: announcementRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AnnouncementFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      publishAt: currentTime,
      expireAt: currentTime,
      createdDate: currentTime,
    };
  }

  private convertAnnouncementRawValueToAnnouncement(
    rawAnnouncement: AnnouncementFormRawValue | NewAnnouncementFormRawValue,
  ): IAnnouncement | NewAnnouncement {
    return {
      ...rawAnnouncement,
      publishAt: dayjs(rawAnnouncement.publishAt, DATE_TIME_FORMAT),
      expireAt: dayjs(rawAnnouncement.expireAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawAnnouncement.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertAnnouncementToAnnouncementRawValue(
    announcement: IAnnouncement | (Partial<NewAnnouncement> & AnnouncementFormDefaults),
  ): AnnouncementFormRawValue | PartialWithRequiredKeyOf<NewAnnouncementFormRawValue> {
    return {
      ...announcement,
      publishAt: announcement.publishAt ? announcement.publishAt.format(DATE_TIME_FORMAT) : undefined,
      expireAt: announcement.expireAt ? announcement.expireAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: announcement.createdDate ? announcement.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
