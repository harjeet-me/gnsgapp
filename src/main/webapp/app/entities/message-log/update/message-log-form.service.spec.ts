import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../message-log.test-samples';

import { MessageLogFormService } from './message-log-form.service';

describe('MessageLog Form Service', () => {
  let service: MessageLogFormService;

  beforeEach(() => {
    service = TestBed.inject(MessageLogFormService);
  });

  describe('Service methods', () => {
    describe('createMessageLogFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createMessageLogFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            channel: expect.any(Object),
            recipientName: expect.any(Object),
            recipientAddress: expect.any(Object),
            subject: expect.any(Object),
            message: expect.any(Object),
            status: expect.any(Object),
            sentAt: expect.any(Object),
            errorMessage: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });

      it('passing IMessageLog should create a new form with FormGroup', () => {
        const formGroup = service.createMessageLogFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            channel: expect.any(Object),
            recipientName: expect.any(Object),
            recipientAddress: expect.any(Object),
            subject: expect.any(Object),
            message: expect.any(Object),
            status: expect.any(Object),
            sentAt: expect.any(Object),
            errorMessage: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getMessageLog', () => {
      it('should return NewMessageLog for default MessageLog initial value', () => {
        const formGroup = service.createMessageLogFormGroup(sampleWithNewData);

        const messageLog = service.getMessageLog(formGroup);

        expect(messageLog).toMatchObject(sampleWithNewData);
      });

      it('should return NewMessageLog for empty MessageLog initial value', () => {
        const formGroup = service.createMessageLogFormGroup();

        const messageLog = service.getMessageLog(formGroup);

        expect(messageLog).toMatchObject({});
      });

      it('should return IMessageLog', () => {
        const formGroup = service.createMessageLogFormGroup(sampleWithRequiredData);

        const messageLog = service.getMessageLog(formGroup);

        expect(messageLog).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IMessageLog should not enable id FormControl', () => {
        const formGroup = service.createMessageLogFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewMessageLog should disable id FormControl', () => {
        const formGroup = service.createMessageLogFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
