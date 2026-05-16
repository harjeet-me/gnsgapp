import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../anand-karaj-booking.test-samples';

import { AnandKarajBookingFormService } from './anand-karaj-booking-form.service';

describe('AnandKarajBooking Form Service', () => {
  let service: AnandKarajBookingFormService;

  beforeEach(() => {
    service = TestBed.inject(AnandKarajBookingFormService);
  });

  describe('Service methods', () => {
    describe('createAnandKarajBookingFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAnandKarajBookingFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceNo: expect.any(Object),
            externalRefNo: expect.any(Object),
            title: expect.any(Object),
            anandKarajDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            durationMinutes: expect.any(Object),
            status: expect.any(Object),
            contactPerson: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            locationText: expect.any(Object),
            address: expect.any(Object),
            groomName: expect.any(Object),
            groomFatherName: expect.any(Object),
            groomMotherName: expect.any(Object),
            groomAddress: expect.any(Object),
            brideName: expect.any(Object),
            brideFatherName: expect.any(Object),
            brideMotherName: expect.any(Object),
            brideAddress: expect.any(Object),
            amount: expect.any(Object),
            depositPaid: expect.any(Object),
            balanceDue: expect.any(Object),
            paymentStatus: expect.any(Object),
            receiptNo: expect.any(Object),
            sourceChannel: expect.any(Object),
            specialInstructions: expect.any(Object),
            internalNotes: expect.any(Object),
            confirmationText: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
            archived: expect.any(Object),
            location: expect.any(Object),
            assignedGranthi: expect.any(Object),
          }),
        );
      });

      it('passing IAnandKarajBooking should create a new form with FormGroup', () => {
        const formGroup = service.createAnandKarajBookingFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceNo: expect.any(Object),
            externalRefNo: expect.any(Object),
            title: expect.any(Object),
            anandKarajDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            durationMinutes: expect.any(Object),
            status: expect.any(Object),
            contactPerson: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            locationText: expect.any(Object),
            address: expect.any(Object),
            groomName: expect.any(Object),
            groomFatherName: expect.any(Object),
            groomMotherName: expect.any(Object),
            groomAddress: expect.any(Object),
            brideName: expect.any(Object),
            brideFatherName: expect.any(Object),
            brideMotherName: expect.any(Object),
            brideAddress: expect.any(Object),
            amount: expect.any(Object),
            depositPaid: expect.any(Object),
            balanceDue: expect.any(Object),
            paymentStatus: expect.any(Object),
            receiptNo: expect.any(Object),
            sourceChannel: expect.any(Object),
            specialInstructions: expect.any(Object),
            internalNotes: expect.any(Object),
            confirmationText: expect.any(Object),
            extraData: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            lastModifiedDate: expect.any(Object),
            lastModifiedBy: expect.any(Object),
            archived: expect.any(Object),
            location: expect.any(Object),
            assignedGranthi: expect.any(Object),
          }),
        );
      });
    });

    describe('getAnandKarajBooking', () => {
      it('should return NewAnandKarajBooking for default AnandKarajBooking initial value', () => {
        const formGroup = service.createAnandKarajBookingFormGroup(sampleWithNewData);

        const anandKarajBooking = service.getAnandKarajBooking(formGroup);

        expect(anandKarajBooking).toMatchObject(sampleWithNewData);
      });

      it('should return NewAnandKarajBooking for empty AnandKarajBooking initial value', () => {
        const formGroup = service.createAnandKarajBookingFormGroup();

        const anandKarajBooking = service.getAnandKarajBooking(formGroup);

        expect(anandKarajBooking).toMatchObject({});
      });

      it('should return IAnandKarajBooking', () => {
        const formGroup = service.createAnandKarajBookingFormGroup(sampleWithRequiredData);

        const anandKarajBooking = service.getAnandKarajBooking(formGroup);

        expect(anandKarajBooking).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAnandKarajBooking should not enable id FormControl', () => {
        const formGroup = service.createAnandKarajBookingFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAnandKarajBooking should disable id FormControl', () => {
        const formGroup = service.createAnandKarajBookingFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
