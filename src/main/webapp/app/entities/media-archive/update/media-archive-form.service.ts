import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IMediaArchive, NewMediaArchive } from '../media-archive.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMediaArchive for edit and NewMediaArchiveFormGroupInput for create.
 */
type MediaArchiveFormGroupInput = IMediaArchive | PartialWithRequiredKeyOf<NewMediaArchive>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMediaArchive | NewMediaArchive> = Omit<T, 'createdDate'> & {
  createdDate?: string | null;
};

type MediaArchiveFormRawValue = FormValueOf<IMediaArchive>;

type NewMediaArchiveFormRawValue = FormValueOf<NewMediaArchive>;

type MediaArchiveFormDefaults = Pick<NewMediaArchive, 'id' | 'published' | 'createdDate'>;

type MediaArchiveFormGroupContent = {
  id: FormControl<MediaArchiveFormRawValue['id'] | NewMediaArchive['id']>;
  title: FormControl<MediaArchiveFormRawValue['title']>;
  uploadableMediaType: FormControl<MediaArchiveFormRawValue['uploadableMediaType']>;
  mediaDate: FormControl<MediaArchiveFormRawValue['mediaDate']>;
  referenceType: FormControl<MediaArchiveFormRawValue['referenceType']>;
  referenceNo: FormControl<MediaArchiveFormRawValue['referenceNo']>;
  fileUrl: FormControl<MediaArchiveFormRawValue['fileUrl']>;
  thumbnailUrl: FormControl<MediaArchiveFormRawValue['thumbnailUrl']>;
  speakerOrJathaName: FormControl<MediaArchiveFormRawValue['speakerOrJathaName']>;
  description: FormControl<MediaArchiveFormRawValue['description']>;
  tags: FormControl<MediaArchiveFormRawValue['tags']>;
  published: FormControl<MediaArchiveFormRawValue['published']>;
  createdDate: FormControl<MediaArchiveFormRawValue['createdDate']>;
  createdBy: FormControl<MediaArchiveFormRawValue['createdBy']>;
};

export type MediaArchiveFormGroup = FormGroup<MediaArchiveFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class MediaArchiveFormService {
  createMediaArchiveFormGroup(mediaArchive?: MediaArchiveFormGroupInput): MediaArchiveFormGroup {
    const mediaArchiveRawValue = this.convertMediaArchiveToMediaArchiveRawValue({
      ...this.getFormDefaults(),
      ...(mediaArchive ?? { id: null }),
    });
    return new FormGroup<MediaArchiveFormGroupContent>({
      id: new FormControl(
        { value: mediaArchiveRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      title: new FormControl(mediaArchiveRawValue.title, {
        validators: [Validators.required, Validators.maxLength(180)],
      }),
      uploadableMediaType: new FormControl(mediaArchiveRawValue.uploadableMediaType, {
        validators: [Validators.required],
      }),
      mediaDate: new FormControl(mediaArchiveRawValue.mediaDate),
      referenceType: new FormControl(mediaArchiveRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(mediaArchiveRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      fileUrl: new FormControl(mediaArchiveRawValue.fileUrl, {
        validators: [Validators.maxLength(500)],
      }),
      thumbnailUrl: new FormControl(mediaArchiveRawValue.thumbnailUrl, {
        validators: [Validators.maxLength(500)],
      }),
      speakerOrJathaName: new FormControl(mediaArchiveRawValue.speakerOrJathaName, {
        validators: [Validators.maxLength(150)],
      }),
      description: new FormControl(mediaArchiveRawValue.description),
      tags: new FormControl(mediaArchiveRawValue.tags, {
        validators: [Validators.maxLength(500)],
      }),
      published: new FormControl(mediaArchiveRawValue.published),
      createdDate: new FormControl(mediaArchiveRawValue.createdDate),
      createdBy: new FormControl(mediaArchiveRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getMediaArchive(form: MediaArchiveFormGroup): IMediaArchive | NewMediaArchive {
    return this.convertMediaArchiveRawValueToMediaArchive(form.getRawValue() as MediaArchiveFormRawValue | NewMediaArchiveFormRawValue);
  }

  resetForm(form: MediaArchiveFormGroup, mediaArchive: MediaArchiveFormGroupInput): void {
    const mediaArchiveRawValue = this.convertMediaArchiveToMediaArchiveRawValue({ ...this.getFormDefaults(), ...mediaArchive });
    form.reset({
      ...mediaArchiveRawValue,
      id: { value: mediaArchiveRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): MediaArchiveFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      published: false,
      createdDate: currentTime,
    };
  }

  private convertMediaArchiveRawValueToMediaArchive(
    rawMediaArchive: MediaArchiveFormRawValue | NewMediaArchiveFormRawValue,
  ): IMediaArchive | NewMediaArchive {
    return {
      ...rawMediaArchive,
      createdDate: dayjs(rawMediaArchive.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertMediaArchiveToMediaArchiveRawValue(
    mediaArchive: IMediaArchive | (Partial<NewMediaArchive> & MediaArchiveFormDefaults),
  ): MediaArchiveFormRawValue | PartialWithRequiredKeyOf<NewMediaArchiveFormRawValue> {
    return {
      ...mediaArchive,
      createdDate: mediaArchive.createdDate ? mediaArchive.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
