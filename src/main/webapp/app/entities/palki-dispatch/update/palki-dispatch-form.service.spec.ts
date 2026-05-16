import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../palki-dispatch.test-samples';

import { PalkiDispatchFormService } from './palki-dispatch-form.service';

describe('PalkiDispatch Form Service', () => {
  let service: PalkiDispatchFormService;

  beforeEach(() => {
    service = TestBed.inject(PalkiDispatchFormService);
  });

  describe('Service methods', () => {
    describe('createPalkiDispatchFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPalkiDispatchFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dispatchNo: expect.any(Object),
            dispatchDate: expect.any(Object),
            pickupTime: expect.any(Object),
            returnTime: expect.any(Object),
            status: expect.any(Object),
            requesterName: expect.any(Object),
            phone: expect.any(Object),
            address: expect.any(Object),
            transportType: expect.any(Object),
            vehicleNo: expect.any(Object),
            driverName: expect.any(Object),
            driverPhone: expect.any(Object),
            dispatchedBy: expect.any(Object),
            receivedBy: expect.any(Object),
            returnedReceivedBy: expect.any(Object),
            rumaleCount: expect.any(Object),
            palkiItems: expect.any(Object),
            dispatchCondition: expect.any(Object),
            returnCondition: expect.any(Object),
            securityDeposit: expect.any(Object),
            damageCharge: expect.any(Object),
            notes: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            booking: expect.any(Object),
          }),
        );
      });

      it('passing IPalkiDispatch should create a new form with FormGroup', () => {
        const formGroup = service.createPalkiDispatchFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dispatchNo: expect.any(Object),
            dispatchDate: expect.any(Object),
            pickupTime: expect.any(Object),
            returnTime: expect.any(Object),
            status: expect.any(Object),
            requesterName: expect.any(Object),
            phone: expect.any(Object),
            address: expect.any(Object),
            transportType: expect.any(Object),
            vehicleNo: expect.any(Object),
            driverName: expect.any(Object),
            driverPhone: expect.any(Object),
            dispatchedBy: expect.any(Object),
            receivedBy: expect.any(Object),
            returnedReceivedBy: expect.any(Object),
            rumaleCount: expect.any(Object),
            palkiItems: expect.any(Object),
            dispatchCondition: expect.any(Object),
            returnCondition: expect.any(Object),
            securityDeposit: expect.any(Object),
            damageCharge: expect.any(Object),
            notes: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            booking: expect.any(Object),
          }),
        );
      });
    });

    describe('getPalkiDispatch', () => {
      it('should return NewPalkiDispatch for default PalkiDispatch initial value', () => {
        const formGroup = service.createPalkiDispatchFormGroup(sampleWithNewData);

        const palkiDispatch = service.getPalkiDispatch(formGroup);

        expect(palkiDispatch).toMatchObject(sampleWithNewData);
      });

      it('should return NewPalkiDispatch for empty PalkiDispatch initial value', () => {
        const formGroup = service.createPalkiDispatchFormGroup();

        const palkiDispatch = service.getPalkiDispatch(formGroup);

        expect(palkiDispatch).toMatchObject({});
      });

      it('should return IPalkiDispatch', () => {
        const formGroup = service.createPalkiDispatchFormGroup(sampleWithRequiredData);

        const palkiDispatch = service.getPalkiDispatch(formGroup);

        expect(palkiDispatch).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPalkiDispatch should not enable id FormControl', () => {
        const formGroup = service.createPalkiDispatchFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPalkiDispatch should disable id FormControl', () => {
        const formGroup = service.createPalkiDispatchFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
