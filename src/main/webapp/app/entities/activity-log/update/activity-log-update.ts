import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IActivityLog } from '../activity-log.model';
import { ActivityLogService } from '../service/activity-log.service';

import { ActivityLogFormGroup, ActivityLogFormService } from './activity-log-form.service';

@Component({
  selector: 'jhi-activity-log-update',
  templateUrl: './activity-log-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class ActivityLogUpdate implements OnInit {
  readonly isSaving = signal(false);
  activityLog: IActivityLog | null = null;

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected activityLogService = inject(ActivityLogService);
  protected activityLogFormService = inject(ActivityLogFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ActivityLogFormGroup = this.activityLogFormService.createActivityLogFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ activityLog }) => {
      this.activityLog = activityLog;
      if (activityLog) {
        this.updateForm(activityLog);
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
    const activityLog = this.activityLogFormService.getActivityLog(this.editForm);
    if (activityLog.id === null) {
      this.subscribeToSaveResponse(this.activityLogService.create(activityLog));
    } else {
      this.subscribeToSaveResponse(this.activityLogService.update(activityLog));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IActivityLog | null>): void {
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

  protected updateForm(activityLog: IActivityLog): void {
    this.activityLog = activityLog;
    this.activityLogFormService.resetForm(this.editForm, activityLog);
  }
}
