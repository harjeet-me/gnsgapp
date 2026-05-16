import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../automation-job-log.test-samples';

import { AutomationJobLogFormService } from './automation-job-log-form.service';

describe('AutomationJobLog Form Service', () => {
  let service: AutomationJobLogFormService;

  beforeEach(() => {
    service = TestBed.inject(AutomationJobLogFormService);
  });

  describe('Service methods', () => {
    describe('createAutomationJobLogFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAutomationJobLogFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            jobName: expect.any(Object),
            jobType: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            status: expect.any(Object),
            startedAt: expect.any(Object),
            finishedAt: expect.any(Object),
            recordsProcessed: expect.any(Object),
            successCount: expect.any(Object),
            failureCount: expect.any(Object),
            errorMessage: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });

      it('passing IAutomationJobLog should create a new form with FormGroup', () => {
        const formGroup = service.createAutomationJobLogFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            jobName: expect.any(Object),
            jobType: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            status: expect.any(Object),
            startedAt: expect.any(Object),
            finishedAt: expect.any(Object),
            recordsProcessed: expect.any(Object),
            successCount: expect.any(Object),
            failureCount: expect.any(Object),
            errorMessage: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getAutomationJobLog', () => {
      it('should return NewAutomationJobLog for default AutomationJobLog initial value', () => {
        const formGroup = service.createAutomationJobLogFormGroup(sampleWithNewData);

        const automationJobLog = service.getAutomationJobLog(formGroup);

        expect(automationJobLog).toMatchObject(sampleWithNewData);
      });

      it('should return NewAutomationJobLog for empty AutomationJobLog initial value', () => {
        const formGroup = service.createAutomationJobLogFormGroup();

        const automationJobLog = service.getAutomationJobLog(formGroup);

        expect(automationJobLog).toMatchObject({});
      });

      it('should return IAutomationJobLog', () => {
        const formGroup = service.createAutomationJobLogFormGroup(sampleWithRequiredData);

        const automationJobLog = service.getAutomationJobLog(formGroup);

        expect(automationJobLog).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAutomationJobLog should not enable id FormControl', () => {
        const formGroup = service.createAutomationJobLogFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAutomationJobLog should disable id FormControl', () => {
        const formGroup = service.createAutomationJobLogFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
