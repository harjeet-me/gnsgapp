import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../roster-duty.test-samples';

import { RosterDutyFormService } from './roster-duty-form.service';

describe('RosterDuty Form Service', () => {
  let service: RosterDutyFormService;

  beforeEach(() => {
    service = TestBed.inject(RosterDutyFormService);
  });

  describe('Service methods', () => {
    describe('createRosterDutyFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createRosterDutyFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dutyDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            dutyName: expect.any(Object),
            dutyCategory: expect.any(Object),
            locationText: expect.any(Object),
            status: expect.any(Object),
            attendanceStatus: expect.any(Object),
            assignedAt: expect.any(Object),
            respondedAt: expect.any(Object),
            declineReason: expect.any(Object),
            rateAmount: expect.any(Object),
            calculatedAmount: expect.any(Object),
            paymentEligible: expect.any(Object),
            paymentGenerated: expect.any(Object),
            notes: expect.any(Object),
            completionNotes: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
            archived: expect.any(Object),
            assignedGranthi: expect.any(Object),
            booking: expect.any(Object),
            anandKarajBooking: expect.any(Object),
          }),
        );
      });

      it('passing IRosterDuty should create a new form with FormGroup', () => {
        const formGroup = service.createRosterDutyFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dutyDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            dutyName: expect.any(Object),
            dutyCategory: expect.any(Object),
            locationText: expect.any(Object),
            status: expect.any(Object),
            attendanceStatus: expect.any(Object),
            assignedAt: expect.any(Object),
            respondedAt: expect.any(Object),
            declineReason: expect.any(Object),
            rateAmount: expect.any(Object),
            calculatedAmount: expect.any(Object),
            paymentEligible: expect.any(Object),
            paymentGenerated: expect.any(Object),
            notes: expect.any(Object),
            completionNotes: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
            archived: expect.any(Object),
            assignedGranthi: expect.any(Object),
            booking: expect.any(Object),
            anandKarajBooking: expect.any(Object),
          }),
        );
      });
    });

    describe('getRosterDuty', () => {
      it('should return NewRosterDuty for default RosterDuty initial value', () => {
        const formGroup = service.createRosterDutyFormGroup(sampleWithNewData);

        const rosterDuty = service.getRosterDuty(formGroup);

        expect(rosterDuty).toMatchObject(sampleWithNewData);
      });

      it('should return NewRosterDuty for empty RosterDuty initial value', () => {
        const formGroup = service.createRosterDutyFormGroup();

        const rosterDuty = service.getRosterDuty(formGroup);

        expect(rosterDuty).toMatchObject({});
      });

      it('should return IRosterDuty', () => {
        const formGroup = service.createRosterDutyFormGroup(sampleWithRequiredData);

        const rosterDuty = service.getRosterDuty(formGroup);

        expect(rosterDuty).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IRosterDuty should not enable id FormControl', () => {
        const formGroup = service.createRosterDutyFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewRosterDuty should disable id FormControl', () => {
        const formGroup = service.createRosterDutyFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
