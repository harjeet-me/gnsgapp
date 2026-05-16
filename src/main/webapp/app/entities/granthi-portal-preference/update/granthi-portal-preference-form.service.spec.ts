import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../granthi-portal-preference.test-samples';

import { GranthiPortalPreferenceFormService } from './granthi-portal-preference-form.service';

describe('GranthiPortalPreference Form Service', () => {
  let service: GranthiPortalPreferenceFormService;

  beforeEach(() => {
    service = TestBed.inject(GranthiPortalPreferenceFormService);
  });

  describe('Service methods', () => {
    describe('createGranthiPortalPreferenceFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            loginEmail: expect.any(Object),
            allowEmailNotification: expect.any(Object),
            allowSmsNotification: expect.any(Object),
            allowWhatsappNotification: expect.any(Object),
            showUpcomingPayments: expect.any(Object),
            notes: expect.any(Object),
            granthi: expect.any(Object),
          }),
        );
      });

      it('passing IGranthiPortalPreference should create a new form with FormGroup', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            loginEmail: expect.any(Object),
            allowEmailNotification: expect.any(Object),
            allowSmsNotification: expect.any(Object),
            allowWhatsappNotification: expect.any(Object),
            showUpcomingPayments: expect.any(Object),
            notes: expect.any(Object),
            granthi: expect.any(Object),
          }),
        );
      });
    });

    describe('getGranthiPortalPreference', () => {
      it('should return NewGranthiPortalPreference for default GranthiPortalPreference initial value', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup(sampleWithNewData);

        const granthiPortalPreference = service.getGranthiPortalPreference(formGroup);

        expect(granthiPortalPreference).toMatchObject(sampleWithNewData);
      });

      it('should return NewGranthiPortalPreference for empty GranthiPortalPreference initial value', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup();

        const granthiPortalPreference = service.getGranthiPortalPreference(formGroup);

        expect(granthiPortalPreference).toMatchObject({});
      });

      it('should return IGranthiPortalPreference', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup(sampleWithRequiredData);

        const granthiPortalPreference = service.getGranthiPortalPreference(formGroup);

        expect(granthiPortalPreference).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IGranthiPortalPreference should not enable id FormControl', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewGranthiPortalPreference should disable id FormControl', () => {
        const formGroup = service.createGranthiPortalPreferenceFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
