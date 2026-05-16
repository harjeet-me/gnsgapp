import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../payment-line.test-samples';

import { PaymentLineFormService } from './payment-line-form.service';

describe('PaymentLine Form Service', () => {
  let service: PaymentLineFormService;

  beforeEach(() => {
    service = TestBed.inject(PaymentLineFormService);
  });

  describe('Service methods', () => {
    describe('createPaymentLineFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPaymentLineFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            lineType: expect.any(Object),
            lineDate: expect.any(Object),
            description: expect.any(Object),
            quantity: expect.any(Object),
            rate: expect.any(Object),
            amount: expect.any(Object),
            taxAmount: expect.any(Object),
            netAmount: expect.any(Object),
            visibleToGranthi: expect.any(Object),
            notes: expect.any(Object),
            paymentBatch: expect.any(Object),
            granthi: expect.any(Object),
            rosterDuty: expect.any(Object),
          }),
        );
      });

      it('passing IPaymentLine should create a new form with FormGroup', () => {
        const formGroup = service.createPaymentLineFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            lineType: expect.any(Object),
            lineDate: expect.any(Object),
            description: expect.any(Object),
            quantity: expect.any(Object),
            rate: expect.any(Object),
            amount: expect.any(Object),
            taxAmount: expect.any(Object),
            netAmount: expect.any(Object),
            visibleToGranthi: expect.any(Object),
            notes: expect.any(Object),
            paymentBatch: expect.any(Object),
            granthi: expect.any(Object),
            rosterDuty: expect.any(Object),
          }),
        );
      });
    });

    describe('getPaymentLine', () => {
      it('should return NewPaymentLine for default PaymentLine initial value', () => {
        const formGroup = service.createPaymentLineFormGroup(sampleWithNewData);

        const paymentLine = service.getPaymentLine(formGroup);

        expect(paymentLine).toMatchObject(sampleWithNewData);
      });

      it('should return NewPaymentLine for empty PaymentLine initial value', () => {
        const formGroup = service.createPaymentLineFormGroup();

        const paymentLine = service.getPaymentLine(formGroup);

        expect(paymentLine).toMatchObject({});
      });

      it('should return IPaymentLine', () => {
        const formGroup = service.createPaymentLineFormGroup(sampleWithRequiredData);

        const paymentLine = service.getPaymentLine(formGroup);

        expect(paymentLine).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPaymentLine should not enable id FormControl', () => {
        const formGroup = service.createPaymentLineFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPaymentLine should disable id FormControl', () => {
        const formGroup = service.createPaymentLineFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
