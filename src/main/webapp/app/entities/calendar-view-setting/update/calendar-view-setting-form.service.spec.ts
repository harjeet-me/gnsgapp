import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../calendar-view-setting.test-samples';

import { CalendarViewSettingFormService } from './calendar-view-setting-form.service';

describe('CalendarViewSetting Form Service', () => {
  let service: CalendarViewSettingFormService;

  beforeEach(() => {
    service = TestBed.inject(CalendarViewSettingFormService);
  });

  describe('Service methods', () => {
    describe('createCalendarViewSettingFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCalendarViewSettingFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            viewName: expect.any(Object),
            viewType: expect.any(Object),
            isDefault: expect.any(Object),
            showProgramBookings: expect.any(Object),
            showAnandKarajBookings: expect.any(Object),
            showRosterDuties: expect.any(Object),
            showVolunteerDuties: expect.any(Object),
            showPalkiDispatch: expect.any(Object),
            showCancelledEvents: expect.any(Object),
            defaultStartHour: expect.any(Object),
            defaultEndHour: expect.any(Object),
            slotDurationMinutes: expect.any(Object),
            colorProgramBooking: expect.any(Object),
            colorAnandKaraj: expect.any(Object),
            colorRosterDuty: expect.any(Object),
            colorVolunteerDuty: expect.any(Object),
            colorPalkiDispatch: expect.any(Object),
            createdBy: expect.any(Object),
            createdDate: expect.any(Object),
          }),
        );
      });

      it('passing ICalendarViewSetting should create a new form with FormGroup', () => {
        const formGroup = service.createCalendarViewSettingFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            viewName: expect.any(Object),
            viewType: expect.any(Object),
            isDefault: expect.any(Object),
            showProgramBookings: expect.any(Object),
            showAnandKarajBookings: expect.any(Object),
            showRosterDuties: expect.any(Object),
            showVolunteerDuties: expect.any(Object),
            showPalkiDispatch: expect.any(Object),
            showCancelledEvents: expect.any(Object),
            defaultStartHour: expect.any(Object),
            defaultEndHour: expect.any(Object),
            slotDurationMinutes: expect.any(Object),
            colorProgramBooking: expect.any(Object),
            colorAnandKaraj: expect.any(Object),
            colorRosterDuty: expect.any(Object),
            colorVolunteerDuty: expect.any(Object),
            colorPalkiDispatch: expect.any(Object),
            createdBy: expect.any(Object),
            createdDate: expect.any(Object),
          }),
        );
      });
    });

    describe('getCalendarViewSetting', () => {
      it('should return NewCalendarViewSetting for default CalendarViewSetting initial value', () => {
        const formGroup = service.createCalendarViewSettingFormGroup(sampleWithNewData);

        const calendarViewSetting = service.getCalendarViewSetting(formGroup);

        expect(calendarViewSetting).toMatchObject(sampleWithNewData);
      });

      it('should return NewCalendarViewSetting for empty CalendarViewSetting initial value', () => {
        const formGroup = service.createCalendarViewSettingFormGroup();

        const calendarViewSetting = service.getCalendarViewSetting(formGroup);

        expect(calendarViewSetting).toMatchObject({});
      });

      it('should return ICalendarViewSetting', () => {
        const formGroup = service.createCalendarViewSettingFormGroup(sampleWithRequiredData);

        const calendarViewSetting = service.getCalendarViewSetting(formGroup);

        expect(calendarViewSetting).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICalendarViewSetting should not enable id FormControl', () => {
        const formGroup = service.createCalendarViewSettingFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCalendarViewSetting should disable id FormControl', () => {
        const formGroup = service.createCalendarViewSettingFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
