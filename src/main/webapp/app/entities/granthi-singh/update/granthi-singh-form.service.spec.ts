import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../granthi-singh.test-samples';

import { GranthiSinghFormService } from './granthi-singh-form.service';

describe('GranthiSingh Form Service', () => {
  let service: GranthiSinghFormService;

  beforeEach(() => {
    service = TestBed.inject(GranthiSinghFormService);
  });

  describe('Service methods', () => {
    describe('createGranthiSinghFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createGranthiSinghFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            granthiType: expect.any(Object),
            employeeNo: expect.any(Object),
            fullName: expect.any(Object),
            displayName: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            emergencyContactName: expect.any(Object),
            emergencyContactPhone: expect.any(Object),
            address: expect.any(Object),
            skills: expect.any(Object),
            defaultHourlyRate: expect.any(Object),
            defaultProgramRate: expect.any(Object),
            paymentMethod: expect.any(Object),
            bankOrPaymentNote: expect.any(Object),
            notes: expect.any(Object),
            status: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
          }),
        );
      });

      it('passing IGranthiSingh should create a new form with FormGroup', () => {
        const formGroup = service.createGranthiSinghFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            granthiType: expect.any(Object),
            employeeNo: expect.any(Object),
            fullName: expect.any(Object),
            displayName: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            emergencyContactName: expect.any(Object),
            emergencyContactPhone: expect.any(Object),
            address: expect.any(Object),
            skills: expect.any(Object),
            defaultHourlyRate: expect.any(Object),
            defaultProgramRate: expect.any(Object),
            paymentMethod: expect.any(Object),
            bankOrPaymentNote: expect.any(Object),
            notes: expect.any(Object),
            status: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getGranthiSingh', () => {
      it('should return NewGranthiSingh for default GranthiSingh initial value', () => {
        const formGroup = service.createGranthiSinghFormGroup(sampleWithNewData);

        const granthiSingh = service.getGranthiSingh(formGroup);

        expect(granthiSingh).toMatchObject(sampleWithNewData);
      });

      it('should return NewGranthiSingh for empty GranthiSingh initial value', () => {
        const formGroup = service.createGranthiSinghFormGroup();

        const granthiSingh = service.getGranthiSingh(formGroup);

        expect(granthiSingh).toMatchObject({});
      });

      it('should return IGranthiSingh', () => {
        const formGroup = service.createGranthiSinghFormGroup(sampleWithRequiredData);

        const granthiSingh = service.getGranthiSingh(formGroup);

        expect(granthiSingh).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IGranthiSingh should not enable id FormControl', () => {
        const formGroup = service.createGranthiSinghFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewGranthiSingh should disable id FormControl', () => {
        const formGroup = service.createGranthiSinghFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
