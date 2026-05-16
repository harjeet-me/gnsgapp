import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../audit-event.test-samples';

import { AuditEventFormService } from './audit-event-form.service';

describe('AuditEvent Form Service', () => {
  let service: AuditEventFormService;

  beforeEach(() => {
    service = TestBed.inject(AuditEventFormService);
  });

  describe('Service methods', () => {
    describe('createAuditEventFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAuditEventFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            entityName: expect.any(Object),
            entityId: expect.any(Object),
            action: expect.any(Object),
            oldValue: expect.any(Object),
            newValue: expect.any(Object),
            changedBy: expect.any(Object),
            changedAt: expect.any(Object),
            ipAddress: expect.any(Object),
            userAgent: expect.any(Object),
          }),
        );
      });

      it('passing IAuditEvent should create a new form with FormGroup', () => {
        const formGroup = service.createAuditEventFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            entityName: expect.any(Object),
            entityId: expect.any(Object),
            action: expect.any(Object),
            oldValue: expect.any(Object),
            newValue: expect.any(Object),
            changedBy: expect.any(Object),
            changedAt: expect.any(Object),
            ipAddress: expect.any(Object),
            userAgent: expect.any(Object),
          }),
        );
      });
    });

    describe('getAuditEvent', () => {
      it('should return NewAuditEvent for default AuditEvent initial value', () => {
        const formGroup = service.createAuditEventFormGroup(sampleWithNewData);

        const auditEvent = service.getAuditEvent(formGroup);

        expect(auditEvent).toMatchObject(sampleWithNewData);
      });

      it('should return NewAuditEvent for empty AuditEvent initial value', () => {
        const formGroup = service.createAuditEventFormGroup();

        const auditEvent = service.getAuditEvent(formGroup);

        expect(auditEvent).toMatchObject({});
      });

      it('should return IAuditEvent', () => {
        const formGroup = service.createAuditEventFormGroup(sampleWithRequiredData);

        const auditEvent = service.getAuditEvent(formGroup);

        expect(auditEvent).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAuditEvent should not enable id FormControl', () => {
        const formGroup = service.createAuditEventFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAuditEvent should disable id FormControl', () => {
        const formGroup = service.createAuditEventFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
