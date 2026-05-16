import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAutomationJobLog } from '../automation-job-log.model';
import { AutomationJobLogService } from '../service/automation-job-log.service';

import { AutomationJobLogFormService } from './automation-job-log-form.service';
import { AutomationJobLogUpdate } from './automation-job-log-update';

describe('AutomationJobLog Management Update Component', () => {
  let comp: AutomationJobLogUpdate;
  let fixture: ComponentFixture<AutomationJobLogUpdate>;
  let activatedRoute: ActivatedRoute;
  let automationJobLogFormService: AutomationJobLogFormService;
  let automationJobLogService: AutomationJobLogService;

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

    fixture = TestBed.createComponent(AutomationJobLogUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    automationJobLogFormService = TestBed.inject(AutomationJobLogFormService);
    automationJobLogService = TestBed.inject(AutomationJobLogService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const automationJobLog: IAutomationJobLog = { id: 686 };

      activatedRoute.data = of({ automationJobLog });
      comp.ngOnInit();

      expect(comp.automationJobLog).toEqual(automationJobLog);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAutomationJobLog>();
      const automationJobLog = { id: 20300 };
      vitest.spyOn(automationJobLogFormService, 'getAutomationJobLog').mockReturnValue(automationJobLog);
      vitest.spyOn(automationJobLogService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ automationJobLog });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(automationJobLog);
      saveSubject.complete();

      // THEN
      expect(automationJobLogFormService.getAutomationJobLog).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(automationJobLogService.update).toHaveBeenCalledWith(expect.objectContaining(automationJobLog));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAutomationJobLog>();
      const automationJobLog = { id: 20300 };
      vitest.spyOn(automationJobLogFormService, 'getAutomationJobLog').mockReturnValue({ id: null });
      vitest.spyOn(automationJobLogService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ automationJobLog: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(automationJobLog);
      saveSubject.complete();

      // THEN
      expect(automationJobLogFormService.getAutomationJobLog).toHaveBeenCalled();
      expect(automationJobLogService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IAutomationJobLog>();
      const automationJobLog = { id: 20300 };
      vitest.spyOn(automationJobLogService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ automationJobLog });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(automationJobLogService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
