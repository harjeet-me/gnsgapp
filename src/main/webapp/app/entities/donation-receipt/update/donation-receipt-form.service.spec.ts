import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../donation-receipt.test-samples';

import { DonationReceiptFormService } from './donation-receipt-form.service';

describe('DonationReceipt Form Service', () => {
  let service: DonationReceiptFormService;

  beforeEach(() => {
    service = TestBed.inject(DonationReceiptFormService);
  });

  describe('Service methods', () => {
    describe('createDonationReceiptFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDonationReceiptFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            receiptNo: expect.any(Object),
            donorName: expect.any(Object),
            donorPhone: expect.any(Object),
            donorEmail: expect.any(Object),
            donorAddress: expect.any(Object),
            donationDate: expect.any(Object),
            amount: expect.any(Object),
            donationCategory: expect.any(Object),
            paymentMethod: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            status: expect.any(Object),
            receiptText: expect.any(Object),
            emailedAt: expect.any(Object),
            issuedBy: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });

      it('passing IDonationReceipt should create a new form with FormGroup', () => {
        const formGroup = service.createDonationReceiptFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            receiptNo: expect.any(Object),
            donorName: expect.any(Object),
            donorPhone: expect.any(Object),
            donorEmail: expect.any(Object),
            donorAddress: expect.any(Object),
            donationDate: expect.any(Object),
            amount: expect.any(Object),
            donationCategory: expect.any(Object),
            paymentMethod: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            status: expect.any(Object),
            receiptText: expect.any(Object),
            emailedAt: expect.any(Object),
            issuedBy: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getDonationReceipt', () => {
      it('should return NewDonationReceipt for default DonationReceipt initial value', () => {
        const formGroup = service.createDonationReceiptFormGroup(sampleWithNewData);

        const donationReceipt = service.getDonationReceipt(formGroup);

        expect(donationReceipt).toMatchObject(sampleWithNewData);
      });

      it('should return NewDonationReceipt for empty DonationReceipt initial value', () => {
        const formGroup = service.createDonationReceiptFormGroup();

        const donationReceipt = service.getDonationReceipt(formGroup);

        expect(donationReceipt).toMatchObject({});
      });

      it('should return IDonationReceipt', () => {
        const formGroup = service.createDonationReceiptFormGroup(sampleWithRequiredData);

        const donationReceipt = service.getDonationReceipt(formGroup);

        expect(donationReceipt).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDonationReceipt should not enable id FormControl', () => {
        const formGroup = service.createDonationReceiptFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDonationReceipt should disable id FormControl', () => {
        const formGroup = service.createDonationReceiptFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
