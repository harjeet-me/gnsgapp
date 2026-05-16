import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { TaskChecklistService } from '../service/task-checklist.service';
import { ITaskChecklist } from '../task-checklist.model';

import { TaskChecklistFormService } from './task-checklist-form.service';
import { TaskChecklistUpdate } from './task-checklist-update';

describe('TaskChecklist Management Update Component', () => {
  let comp: TaskChecklistUpdate;
  let fixture: ComponentFixture<TaskChecklistUpdate>;
  let activatedRoute: ActivatedRoute;
  let taskChecklistFormService: TaskChecklistFormService;
  let taskChecklistService: TaskChecklistService;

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

    fixture = TestBed.createComponent(TaskChecklistUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    taskChecklistFormService = TestBed.inject(TaskChecklistFormService);
    taskChecklistService = TestBed.inject(TaskChecklistService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const taskChecklist: ITaskChecklist = { id: 13316 };

      activatedRoute.data = of({ taskChecklist });
      comp.ngOnInit();

      expect(comp.taskChecklist).toEqual(taskChecklist);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ITaskChecklist>();
      const taskChecklist = { id: 26935 };
      vitest.spyOn(taskChecklistFormService, 'getTaskChecklist').mockReturnValue(taskChecklist);
      vitest.spyOn(taskChecklistService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ taskChecklist });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(taskChecklist);
      saveSubject.complete();

      // THEN
      expect(taskChecklistFormService.getTaskChecklist).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(taskChecklistService.update).toHaveBeenCalledWith(expect.objectContaining(taskChecklist));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ITaskChecklist>();
      const taskChecklist = { id: 26935 };
      vitest.spyOn(taskChecklistFormService, 'getTaskChecklist').mockReturnValue({ id: null });
      vitest.spyOn(taskChecklistService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ taskChecklist: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(taskChecklist);
      saveSubject.complete();

      // THEN
      expect(taskChecklistFormService.getTaskChecklist).toHaveBeenCalled();
      expect(taskChecklistService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ITaskChecklist>();
      const taskChecklist = { id: 26935 };
      vitest.spyOn(taskChecklistService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ taskChecklist });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(taskChecklistService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
