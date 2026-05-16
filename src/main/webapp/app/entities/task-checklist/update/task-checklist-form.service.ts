import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ITaskChecklist, NewTaskChecklist } from '../task-checklist.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITaskChecklist for edit and NewTaskChecklistFormGroupInput for create.
 */
type TaskChecklistFormGroupInput = ITaskChecklist | PartialWithRequiredKeyOf<NewTaskChecklist>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ITaskChecklist | NewTaskChecklist> = Omit<T, 'completedAt' | 'createdDate'> & {
  completedAt?: string | null;
  createdDate?: string | null;
};

type TaskChecklistFormRawValue = FormValueOf<ITaskChecklist>;

type NewTaskChecklistFormRawValue = FormValueOf<NewTaskChecklist>;

type TaskChecklistFormDefaults = Pick<NewTaskChecklist, 'id' | 'completedAt' | 'createdDate'>;

type TaskChecklistFormGroupContent = {
  id: FormControl<TaskChecklistFormRawValue['id'] | NewTaskChecklist['id']>;
  referenceType: FormControl<TaskChecklistFormRawValue['referenceType']>;
  referenceNo: FormControl<TaskChecklistFormRawValue['referenceNo']>;
  taskName: FormControl<TaskChecklistFormRawValue['taskName']>;
  taskCategory: FormControl<TaskChecklistFormRawValue['taskCategory']>;
  dueDate: FormControl<TaskChecklistFormRawValue['dueDate']>;
  dueTime: FormControl<TaskChecklistFormRawValue['dueTime']>;
  assignedTo: FormControl<TaskChecklistFormRawValue['assignedTo']>;
  status: FormControl<TaskChecklistFormRawValue['status']>;
  completedAt: FormControl<TaskChecklistFormRawValue['completedAt']>;
  completedBy: FormControl<TaskChecklistFormRawValue['completedBy']>;
  notes: FormControl<TaskChecklistFormRawValue['notes']>;
  createdDate: FormControl<TaskChecklistFormRawValue['createdDate']>;
  createdBy: FormControl<TaskChecklistFormRawValue['createdBy']>;
};

export type TaskChecklistFormGroup = FormGroup<TaskChecklistFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class TaskChecklistFormService {
  createTaskChecklistFormGroup(taskChecklist?: TaskChecklistFormGroupInput): TaskChecklistFormGroup {
    const taskChecklistRawValue = this.convertTaskChecklistToTaskChecklistRawValue({
      ...this.getFormDefaults(),
      ...(taskChecklist ?? { id: null }),
    });
    return new FormGroup<TaskChecklistFormGroupContent>({
      id: new FormControl(
        { value: taskChecklistRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      referenceType: new FormControl(taskChecklistRawValue.referenceType, {
        validators: [Validators.maxLength(80)],
      }),
      referenceNo: new FormControl(taskChecklistRawValue.referenceNo, {
        validators: [Validators.maxLength(80)],
      }),
      taskName: new FormControl(taskChecklistRawValue.taskName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      taskCategory: new FormControl(taskChecklistRawValue.taskCategory, {
        validators: [Validators.maxLength(100)],
      }),
      dueDate: new FormControl(taskChecklistRawValue.dueDate),
      dueTime: new FormControl(taskChecklistRawValue.dueTime, {
        validators: [Validators.maxLength(20)],
      }),
      assignedTo: new FormControl(taskChecklistRawValue.assignedTo, {
        validators: [Validators.maxLength(150)],
      }),
      status: new FormControl(taskChecklistRawValue.status, {
        validators: [Validators.required],
      }),
      completedAt: new FormControl(taskChecklistRawValue.completedAt),
      completedBy: new FormControl(taskChecklistRawValue.completedBy, {
        validators: [Validators.maxLength(100)],
      }),
      notes: new FormControl(taskChecklistRawValue.notes),
      createdDate: new FormControl(taskChecklistRawValue.createdDate),
      createdBy: new FormControl(taskChecklistRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getTaskChecklist(form: TaskChecklistFormGroup): ITaskChecklist | NewTaskChecklist {
    return this.convertTaskChecklistRawValueToTaskChecklist(form.getRawValue() as TaskChecklistFormRawValue | NewTaskChecklistFormRawValue);
  }

  resetForm(form: TaskChecklistFormGroup, taskChecklist: TaskChecklistFormGroupInput): void {
    const taskChecklistRawValue = this.convertTaskChecklistToTaskChecklistRawValue({ ...this.getFormDefaults(), ...taskChecklist });
    form.reset({
      ...taskChecklistRawValue,
      id: { value: taskChecklistRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): TaskChecklistFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      completedAt: currentTime,
      createdDate: currentTime,
    };
  }

  private convertTaskChecklistRawValueToTaskChecklist(
    rawTaskChecklist: TaskChecklistFormRawValue | NewTaskChecklistFormRawValue,
  ): ITaskChecklist | NewTaskChecklist {
    return {
      ...rawTaskChecklist,
      completedAt: dayjs(rawTaskChecklist.completedAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawTaskChecklist.createdDate, DATE_TIME_FORMAT),
    };
  }

  private convertTaskChecklistToTaskChecklistRawValue(
    taskChecklist: ITaskChecklist | (Partial<NewTaskChecklist> & TaskChecklistFormDefaults),
  ): TaskChecklistFormRawValue | PartialWithRequiredKeyOf<NewTaskChecklistFormRawValue> {
    return {
      ...taskChecklist,
      completedAt: taskChecklist.completedAt ? taskChecklist.completedAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: taskChecklist.createdDate ? taskChecklist.createdDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
