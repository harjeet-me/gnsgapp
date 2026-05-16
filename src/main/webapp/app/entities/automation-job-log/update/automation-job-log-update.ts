import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { AutomationStatus } from 'app/entities/enumerations/automation-status.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IAutomationJobLog } from '../automation-job-log.model';
import { AutomationJobLogService } from '../service/automation-job-log.service';

import { AutomationJobLogFormGroup, AutomationJobLogFormService } from './automation-job-log-form.service';

@Component({
  selector: 'jhi-automation-job-log-update',
  templateUrl: './automation-job-log-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class AutomationJobLogUpdate implements OnInit {
  readonly isSaving = signal(false);
  automationJobLog: IAutomationJobLog | null = null;
  automationStatusValues = Object.keys(AutomationStatus);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected automationJobLogService = inject(AutomationJobLogService);
  protected automationJobLogFormService = inject(AutomationJobLogFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AutomationJobLogFormGroup = this.automationJobLogFormService.createAutomationJobLogFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ automationJobLog }) => {
      this.automationJobLog = automationJobLog;
      if (automationJobLog) {
        this.updateForm(automationJobLog);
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
    const automationJobLog = this.automationJobLogFormService.getAutomationJobLog(this.editForm);
    if (automationJobLog.id === null) {
      this.subscribeToSaveResponse(this.automationJobLogService.create(automationJobLog));
    } else {
      this.subscribeToSaveResponse(this.automationJobLogService.update(automationJobLog));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IAutomationJobLog | null>): void {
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

  protected updateForm(automationJobLog: IAutomationJobLog): void {
    this.automationJobLog = automationJobLog;
    this.automationJobLogFormService.resetForm(this.editForm, automationJobLog);
  }
}
