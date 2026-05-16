import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../recurring-program.test-samples';

import { RecurringProgramFormService } from './recurring-program-form.service';

describe('RecurringProgram Form Service', () => {
  let service: RecurringProgramFormService;

  beforeEach(() => {
    service = TestBed.inject(RecurringProgramFormService);
  });

  describe('Service methods', () => {
    describe('createRecurringProgramFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createRecurringProgramFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            category: expect.any(Object),
            frequency: expect.any(Object),
            startDate: expect.any(Object),
            endDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            locationText: expect.any(Object),
            autoCreateBooking: expect.any(Object),
            nextRunDate: expect.any(Object),
            active: expect.any(Object),
            notes: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            programDefinition: expect.any(Object),
            location: expect.any(Object),
          }),
        );
      });

      it('passing IRecurringProgram should create a new form with FormGroup', () => {
        const formGroup = service.createRecurringProgramFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            category: expect.any(Object),
            frequency: expect.any(Object),
            startDate: expect.any(Object),
            endDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            locationText: expect.any(Object),
            autoCreateBooking: expect.any(Object),
            nextRunDate: expect.any(Object),
            active: expect.any(Object),
            notes: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            programDefinition: expect.any(Object),
            location: expect.any(Object),
          }),
        );
      });
    });

    describe('getRecurringProgram', () => {
      it('should return NewRecurringProgram for default RecurringProgram initial value', () => {
        const formGroup = service.createRecurringProgramFormGroup(sampleWithNewData);

        const recurringProgram = service.getRecurringProgram(formGroup);

        expect(recurringProgram).toMatchObject(sampleWithNewData);
      });

      it('should return NewRecurringProgram for empty RecurringProgram initial value', () => {
        const formGroup = service.createRecurringProgramFormGroup();

        const recurringProgram = service.getRecurringProgram(formGroup);

        expect(recurringProgram).toMatchObject({});
      });

      it('should return IRecurringProgram', () => {
        const formGroup = service.createRecurringProgramFormGroup(sampleWithRequiredData);

        const recurringProgram = service.getRecurringProgram(formGroup);

        expect(recurringProgram).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IRecurringProgram should not enable id FormControl', () => {
        const formGroup = service.createRecurringProgramFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewRecurringProgram should disable id FormControl', () => {
        const formGroup = service.createRecurringProgramFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
