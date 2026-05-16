import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IActivityLog } from '../activity-log.model';
import { ActivityLogService } from '../service/activity-log.service';

import { ActivityLogFormService } from './activity-log-form.service';
import { ActivityLogUpdate } from './activity-log-update';

describe('ActivityLog Management Update Component', () => {
  let comp: ActivityLogUpdate;
  let fixture: ComponentFixture<ActivityLogUpdate>;
  let activatedRoute: ActivatedRoute;
  let activityLogFormService: ActivityLogFormService;
  let activityLogService: ActivityLogService;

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

    fixture = TestBed.createComponent(ActivityLogUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    activityLogFormService = TestBed.inject(ActivityLogFormService);
    activityLogService = TestBed.inject(ActivityLogService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const activityLog: IActivityLog = { id: 22052 };

      activatedRoute.data = of({ activityLog });
      comp.ngOnInit();

      expect(comp.activityLog).toEqual(activityLog);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IActivityLog>();
      const activityLog = { id: 27554 };
      vitest.spyOn(activityLogFormService, 'getActivityLog').mockReturnValue(activityLog);
      vitest.spyOn(activityLogService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ activityLog });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(activityLog);
      saveSubject.complete();

      // THEN
      expect(activityLogFormService.getActivityLog).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(activityLogService.update).toHaveBeenCalledWith(expect.objectContaining(activityLog));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IActivityLog>();
      const activityLog = { id: 27554 };
      vitest.spyOn(activityLogFormService, 'getActivityLog').mockReturnValue({ id: null });
      vitest.spyOn(activityLogService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ activityLog: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(activityLog);
      saveSubject.complete();

      // THEN
      expect(activityLogFormService.getActivityLog).toHaveBeenCalled();
      expect(activityLogService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IActivityLog>();
      const activityLog = { id: 27554 };
      vitest.spyOn(activityLogService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ activityLog });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(activityLogService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
