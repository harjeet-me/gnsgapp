import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../volunteer-duty.test-samples';

import { VolunteerDutyFormService } from './volunteer-duty-form.service';

describe('VolunteerDuty Form Service', () => {
  let service: VolunteerDutyFormService;

  beforeEach(() => {
    service = TestBed.inject(VolunteerDutyFormService);
  });

  describe('Service methods', () => {
    describe('createVolunteerDutyFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createVolunteerDutyFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dutyDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            volunteerName: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            dutyName: expect.any(Object),
            dutyArea: expect.any(Object),
            status: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            booking: expect.any(Object),
            anandKarajBooking: expect.any(Object),
          }),
        );
      });

      it('passing IVolunteerDuty should create a new form with FormGroup', () => {
        const formGroup = service.createVolunteerDutyFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dutyDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            volunteerName: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            dutyName: expect.any(Object),
            dutyArea: expect.any(Object),
            status: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            booking: expect.any(Object),
            anandKarajBooking: expect.any(Object),
          }),
        );
      });
    });

    describe('getVolunteerDuty', () => {
      it('should return NewVolunteerDuty for default VolunteerDuty initial value', () => {
        const formGroup = service.createVolunteerDutyFormGroup(sampleWithNewData);

        const volunteerDuty = service.getVolunteerDuty(formGroup);

        expect(volunteerDuty).toMatchObject(sampleWithNewData);
      });

      it('should return NewVolunteerDuty for empty VolunteerDuty initial value', () => {
        const formGroup = service.createVolunteerDutyFormGroup();

        const volunteerDuty = service.getVolunteerDuty(formGroup);

        expect(volunteerDuty).toMatchObject({});
      });

      it('should return IVolunteerDuty', () => {
        const formGroup = service.createVolunteerDutyFormGroup(sampleWithRequiredData);

        const volunteerDuty = service.getVolunteerDuty(formGroup);

        expect(volunteerDuty).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IVolunteerDuty should not enable id FormControl', () => {
        const formGroup = service.createVolunteerDutyFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewVolunteerDuty should disable id FormControl', () => {
        const formGroup = service.createVolunteerDutyFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
