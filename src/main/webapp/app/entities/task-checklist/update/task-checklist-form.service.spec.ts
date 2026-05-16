import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../task-checklist.test-samples';

import { TaskChecklistFormService } from './task-checklist-form.service';

describe('TaskChecklist Form Service', () => {
  let service: TaskChecklistFormService;

  beforeEach(() => {
    service = TestBed.inject(TaskChecklistFormService);
  });

  describe('Service methods', () => {
    describe('createTaskChecklistFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTaskChecklistFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            taskName: expect.any(Object),
            taskCategory: expect.any(Object),
            dueDate: expect.any(Object),
            dueTime: expect.any(Object),
            assignedTo: expect.any(Object),
            status: expect.any(Object),
            completedAt: expect.any(Object),
            completedBy: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });

      it('passing ITaskChecklist should create a new form with FormGroup', () => {
        const formGroup = service.createTaskChecklistFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            referenceType: expect.any(Object),
            referenceNo: expect.any(Object),
            taskName: expect.any(Object),
            taskCategory: expect.any(Object),
            dueDate: expect.any(Object),
            dueTime: expect.any(Object),
            assignedTo: expect.any(Object),
            status: expect.any(Object),
            completedAt: expect.any(Object),
            completedBy: expect.any(Object),
            notes: expect.any(Object),
            createdDate: expect.any(Object),
            createdBy: expect.any(Object),
          }),
        );
      });
    });

    describe('getTaskChecklist', () => {
      it('should return NewTaskChecklist for default TaskChecklist initial value', () => {
        const formGroup = service.createTaskChecklistFormGroup(sampleWithNewData);

        const taskChecklist = service.getTaskChecklist(formGroup);

        expect(taskChecklist).toMatchObject(sampleWithNewData);
      });

      it('should return NewTaskChecklist for empty TaskChecklist initial value', () => {
        const formGroup = service.createTaskChecklistFormGroup();

        const taskChecklist = service.getTaskChecklist(formGroup);

        expect(taskChecklist).toMatchObject({});
      });

      it('should return ITaskChecklist', () => {
        const formGroup = service.createTaskChecklistFormGroup(sampleWithRequiredData);

        const taskChecklist = service.getTaskChecklist(formGroup);

        expect(taskChecklist).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITaskChecklist should not enable id FormControl', () => {
        const formGroup = service.createTaskChecklistFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTaskChecklist should disable id FormControl', () => {
        const formGroup = service.createTaskChecklistFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
