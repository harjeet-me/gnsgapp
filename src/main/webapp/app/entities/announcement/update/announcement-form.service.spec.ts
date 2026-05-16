import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../announcement.test-samples';

import { AnnouncementFormService } from './announcement-form.service';

describe('Announcement Form Service', () => {
  let service: AnnouncementFormService;

  beforeEach(() => {
    service = TestBed.inject(AnnouncementFormService);
  });

  describe('Service methods', () => {
    describe('createAnnouncementFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAnnouncementFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            title: expect.any(Object),
            language: expect.any(Object),
            announcementDate: expect.any(Object),
            publishAt: expect.any(Object),
            expireAt: expect.any(Object),
            channel: expect.any(Object),
            status: expect.any(Object),
            message: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });

      it('passing IAnnouncement should create a new form with FormGroup', () => {
        const formGroup = service.createAnnouncementFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            title: expect.any(Object),
            language: expect.any(Object),
            announcementDate: expect.any(Object),
            publishAt: expect.any(Object),
            expireAt: expect.any(Object),
            channel: expect.any(Object),
            status: expect.any(Object),
            message: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getAnnouncement', () => {
      it('should return NewAnnouncement for default Announcement initial value', () => {
        const formGroup = service.createAnnouncementFormGroup(sampleWithNewData);

        const announcement = service.getAnnouncement(formGroup);

        expect(announcement).toMatchObject(sampleWithNewData);
      });

      it('should return NewAnnouncement for empty Announcement initial value', () => {
        const formGroup = service.createAnnouncementFormGroup();

        const announcement = service.getAnnouncement(formGroup);

        expect(announcement).toMatchObject({});
      });

      it('should return IAnnouncement', () => {
        const formGroup = service.createAnnouncementFormGroup(sampleWithRequiredData);

        const announcement = service.getAnnouncement(formGroup);

        expect(announcement).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAnnouncement should not enable id FormControl', () => {
        const formGroup = service.createAnnouncementFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAnnouncement should disable id FormControl', () => {
        const formGroup = service.createAnnouncementFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
