import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../media-archive.test-samples';

import { MediaArchiveFormService } from './media-archive-form.service';

describe('MediaArchive Form Service', () => {
  let service: MediaArchiveFormService;

  beforeEach(() => {
    service = TestBed.inject(MediaArchiveFormService);
  });

  describe('Service methods', () => {
    describe('createMediaArchiveFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createMediaArchiveFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            title: expect.any(Object),
            uploadableMediaType: expect.any(Object),
            mediaDate: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            fileUrl: expect.any(Object),
            thumbnailUrl: expect.any(Object),
            speakerOrJathaName: expect.any(Object),
            description: expect.any(Object),
            tags: expect.any(Object),
            published: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });

      it('passing IMediaArchive should create a new form with FormGroup', () => {
        const formGroup = service.createMediaArchiveFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            title: expect.any(Object),
            uploadableMediaType: expect.any(Object),
            mediaDate: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            fileUrl: expect.any(Object),
            thumbnailUrl: expect.any(Object),
            speakerOrJathaName: expect.any(Object),
            description: expect.any(Object),
            tags: expect.any(Object),
            published: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getMediaArchive', () => {
      it('should return NewMediaArchive for default MediaArchive initial value', () => {
        const formGroup = service.createMediaArchiveFormGroup(sampleWithNewData);

        const mediaArchive = service.getMediaArchive(formGroup);

        expect(mediaArchive).toMatchObject(sampleWithNewData);
      });

      it('should return NewMediaArchive for empty MediaArchive initial value', () => {
        const formGroup = service.createMediaArchiveFormGroup();

        const mediaArchive = service.getMediaArchive(formGroup);

        expect(mediaArchive).toMatchObject({});
      });

      it('should return IMediaArchive', () => {
        const formGroup = service.createMediaArchiveFormGroup(sampleWithRequiredData);

        const mediaArchive = service.getMediaArchive(formGroup);

        expect(mediaArchive).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IMediaArchive should not enable id FormControl', () => {
        const formGroup = service.createMediaArchiveFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewMediaArchive should disable id FormControl', () => {
        const formGroup = service.createMediaArchiveFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
