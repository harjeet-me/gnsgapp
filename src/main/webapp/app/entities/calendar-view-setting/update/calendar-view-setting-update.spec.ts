import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ICalendarViewSetting } from '../calendar-view-setting.model';
import { CalendarViewSettingService } from '../service/calendar-view-setting.service';

import { CalendarViewSettingFormService } from './calendar-view-setting-form.service';
import { CalendarViewSettingUpdate } from './calendar-view-setting-update';

describe('CalendarViewSetting Management Update Component', () => {
  let comp: CalendarViewSettingUpdate;
  let fixture: ComponentFixture<CalendarViewSettingUpdate>;
  let activatedRoute: ActivatedRoute;
  let calendarViewSettingFormService: CalendarViewSettingFormService;
  let calendarViewSettingService: CalendarViewSettingService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(CalendarViewSettingUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    calendarViewSettingFormService = TestBed.inject(CalendarViewSettingFormService);
    calendarViewSettingService = TestBed.inject(CalendarViewSettingService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const calendarViewSetting: ICalendarViewSetting = { id: 916 };

      activatedRoute.data = of({ calendarViewSetting });
      comp.ngOnInit();

      expect(comp.calendarViewSetting).toEqual(calendarViewSetting);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICalendarViewSetting>();
      const calendarViewSetting = { id: 11218 };
      vitest.spyOn(calendarViewSettingFormService, 'getCalendarViewSetting').mockReturnValue(calendarViewSetting);
      vitest.spyOn(calendarViewSettingService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ calendarViewSetting });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(calendarViewSetting);
      saveSubject.complete();

      // THEN
      expect(calendarViewSettingFormService.getCalendarViewSetting).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(calendarViewSettingService.update).toHaveBeenCalledWith(expect.objectContaining(calendarViewSetting));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICalendarViewSetting>();
      const calendarViewSetting = { id: 11218 };
      vitest.spyOn(calendarViewSettingFormService, 'getCalendarViewSetting').mockReturnValue({ id: null });
      vitest.spyOn(calendarViewSettingService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ calendarViewSetting: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(calendarViewSetting);
      saveSubject.complete();

      // THEN
      expect(calendarViewSettingFormService.getCalendarViewSetting).toHaveBeenCalled();
      expect(calendarViewSettingService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ICalendarViewSetting>();
      const calendarViewSetting = { id: 11218 };
      vitest.spyOn(calendarViewSettingService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ calendarViewSetting });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(calendarViewSettingService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
