import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../duty-attendance.test-samples';

import { DutyAttendanceFormService } from './duty-attendance-form.service';

describe('DutyAttendance Form Service', () => {
  let service: DutyAttendanceFormService;

  beforeEach(() => {
    service = TestBed.inject(DutyAttendanceFormService);
  });

  describe('Service methods', () => {
    describe('createDutyAttendanceFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDutyAttendanceFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            attendanceDate: expect.any(Object),
            checkInTime: expect.any(Object),
            checkOutTime: expect.any(Object),
            status: expect.any(Object),
            markedBy: expect.any(Object),
            gpsLocation: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            rosterDuty: expect.any(Object),
            granthi: expect.any(Object),
          }),
        );
      });

      it('passing IDutyAttendance should create a new form with FormGroup', () => {
        const formGroup = service.createDutyAttendanceFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            attendanceDate: expect.any(Object),
            checkInTime: expect.any(Object),
            checkOutTime: expect.any(Object),
            status: expect.any(Object),
            markedBy: expect.any(Object),
            gpsLocation: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
            rosterDuty: expect.any(Object),
            granthi: expect.any(Object),
          }),
        );
      });
    });

    describe('getDutyAttendance', () => {
      it('should return NewDutyAttendance for default DutyAttendance initial value', () => {
        const formGroup = service.createDutyAttendanceFormGroup(sampleWithNewData);

        const dutyAttendance = service.getDutyAttendance(formGroup);

        expect(dutyAttendance).toMatchObject(sampleWithNewData);
      });

      it('should return NewDutyAttendance for empty DutyAttendance initial value', () => {
        const formGroup = service.createDutyAttendanceFormGroup();

        const dutyAttendance = service.getDutyAttendance(formGroup);

        expect(dutyAttendance).toMatchObject({});
      });

      it('should return IDutyAttendance', () => {
        const formGroup = service.createDutyAttendanceFormGroup(sampleWithRequiredData);

        const dutyAttendance = service.getDutyAttendance(formGroup);

        expect(dutyAttendance).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDutyAttendance should not enable id FormControl', () => {
        const formGroup = service.createDutyAttendanceFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDutyAttendance should disable id FormControl', () => {
        const formGroup = service.createDutyAttendanceFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
