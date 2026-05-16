import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../booking.test-samples';

import { BookingFormService } from './booking-form.service';

describe('Booking Form Service', () => {
  let service: BookingFormService;

  beforeEach(() => {
    service = TestBed.inject(BookingFormService);
  });

  describe('Service methods', () => {
    describe('createBookingFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createBookingFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceNo: expect.any(Object),
            externalRefNo: expect.any(Object),
            category: expect.any(Object),
            title: expect.any(Object),
            requesterName: expect.any(Object),
            contactPerson: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            bookingDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            durationMinutes: expect.any(Object),
            status: expect.any(Object),
            locationText: expect.any(Object),
            address: expect.any(Object),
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
            programDefinition: expect.any(Object),
            location: expect.any(Object),
            assignedGranthi: expect.any(Object),
          }),
        );
      });

      it('passing IBooking should create a new form with FormGroup', () => {
        const formGroup = service.createBookingFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceNo: expect.any(Object),
            externalRefNo: expect.any(Object),
            category: expect.any(Object),
            title: expect.any(Object),
            requesterName: expect.any(Object),
            contactPerson: expect.any(Object),
            phone: expect.any(Object),
            email: expect.any(Object),
            bookingDate: expect.any(Object),
            startTime: expect.any(Object),
            endTime: expect.any(Object),
            durationMinutes: expect.any(Object),
            status: expect.any(Object),
            locationText: expect.any(Object),
            address: expect.any(Object),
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
            programDefinition: expect.any(Object),
            location: expect.any(Object),
            assignedGranthi: expect.any(Object),
          }),
        );
      });
    });

    describe('getBooking', () => {
      it('should return NewBooking for default Booking initial value', () => {
        const formGroup = service.createBookingFormGroup(sampleWithNewData);

        const booking = service.getBooking(formGroup);

        expect(booking).toMatchObject(sampleWithNewData);
      });

      it('should return NewBooking for empty Booking initial value', () => {
        const formGroup = service.createBookingFormGroup();

        const booking = service.getBooking(formGroup);

        expect(booking).toMatchObject({});
      });

      it('should return IBooking', () => {
        const formGroup = service.createBookingFormGroup(sampleWithRequiredData);

        const booking = service.getBooking(formGroup);

        expect(booking).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IBooking should not enable id FormControl', () => {
        const formGroup = service.createBookingFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewBooking should disable id FormControl', () => {
        const formGroup = service.createBookingFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
