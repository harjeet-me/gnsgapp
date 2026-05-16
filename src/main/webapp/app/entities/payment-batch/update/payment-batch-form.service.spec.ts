import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../payment-batch.test-samples';

import { PaymentBatchFormService } from './payment-batch-form.service';

describe('PaymentBatch Form Service', () => {
  let service: PaymentBatchFormService;

  beforeEach(() => {
    service = TestBed.inject(PaymentBatchFormService);
  });

  describe('Service methods', () => {
    describe('createPaymentBatchFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPaymentBatchFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            batchNo: expect.any(Object),
            periodStartDate: expect.any(Object),
            periodEndDate: expect.any(Object),
            totalLines: expect.any(Object),
            totalDuties: expect.any(Object),
            totalAmount: expect.any(Object),
            status: expect.any(Object),
            approvedBy: expect.any(Object),
            approvedDate: expect.any(Object),
            paidDate: expect.any(Object),
            paymentMethod: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
            archived: expect.any(Object),
          }),
        );
      });

      it('passing IPaymentBatch should create a new form with FormGroup', () => {
        const formGroup = service.createPaymentBatchFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            batchNo: expect.any(Object),
            periodStartDate: expect.any(Object),
            periodEndDate: expect.any(Object),
            totalLines: expect.any(Object),
            totalDuties: expect.any(Object),
            totalAmount: expect.any(Object),
            status: expect.any(Object),
            approvedBy: expect.any(Object),
            approvedDate: expect.any(Object),
            paidDate: expect.any(Object),
            paymentMethod: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
            archived: expect.any(Object),
          }),
        );
      });
    });

    describe('getPaymentBatch', () => {
      it('should return NewPaymentBatch for default PaymentBatch initial value', () => {
        const formGroup = service.createPaymentBatchFormGroup(sampleWithNewData);

        const paymentBatch = service.getPaymentBatch(formGroup);

        expect(paymentBatch).toMatchObject(sampleWithNewData);
      });

      it('should return NewPaymentBatch for empty PaymentBatch initial value', () => {
        const formGroup = service.createPaymentBatchFormGroup();

        const paymentBatch = service.getPaymentBatch(formGroup);

        expect(paymentBatch).toMatchObject({});
      });

      it('should return IPaymentBatch', () => {
        const formGroup = service.createPaymentBatchFormGroup(sampleWithRequiredData);

        const paymentBatch = service.getPaymentBatch(formGroup);

        expect(paymentBatch).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPaymentBatch should not enable id FormControl', () => {
        const formGroup = service.createPaymentBatchFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPaymentBatch should disable id FormControl', () => {
        const formGroup = service.createPaymentBatchFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
