import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbInputDatepicker } from '@ng-bootstrap/ng-bootstrap/datepicker';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { TaskStatus } from 'app/entities/enumerations/task-status.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { TaskChecklistService } from '../service/task-checklist.service';
import { ITaskChecklist } from '../task-checklist.model';

import { TaskChecklistFormGroup, TaskChecklistFormService } from './task-checklist-form.service';

@Component({
  selector: 'jhi-task-checklist-update',
  templateUrl: './task-checklist-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class TaskChecklistUpdate implements OnInit {
  readonly isSaving = signal(false);
  taskChecklist: ITaskChecklist | null = null;
  taskStatusValues = Object.keys(TaskStatus);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected taskChecklistService = inject(TaskChecklistService);
  protected taskChecklistFormService = inject(TaskChecklistFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TaskChecklistFormGroup = this.taskChecklistFormService.createTaskChecklistFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ taskChecklist }) => {
      this.taskChecklist = taskChecklist;
      if (taskChecklist) {
        this.updateForm(taskChecklist);
      }
    });
  }

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  setFileData(event: Event, field: string, isImage: boolean): void {
    this.dataUtils.loadFileToForm(event, this.editForm, field, isImage).subscribe({
      error: (err: FileLoadError) =>
        this.eventManager.broadcast(new EventWithContent<AlertErrorModel>('gnsgappApp.error', { ...err, key: `error.file.${err.key}` })),
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const taskChecklist = this.taskChecklistFormService.getTaskChecklist(this.editForm);
    if (taskChecklist.id === null) {
      this.subscribeToSaveResponse(this.taskChecklistService.create(taskChecklist));
    } else {
      this.subscribeToSaveResponse(this.taskChecklistService.update(taskChecklist));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ITaskChecklist | null>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving.set(false);
  }

  protected updateForm(taskChecklist: ITaskChecklist): void {
    this.taskChecklist = taskChecklist;
    this.taskChecklistFormService.resetForm(this.editForm, taskChecklist);
  }
}
