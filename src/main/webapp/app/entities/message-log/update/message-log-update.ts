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
import { IMessageLog } from '../message-log.model';
import { MessageLogService } from '../service/message-log.service';

import { MessageLogFormGroup, MessageLogFormService } from './message-log-form.service';

@Component({
  selector: 'jhi-message-log-update',
  templateUrl: './message-log-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class MessageLogUpdate implements OnInit {
  readonly isSaving = signal(false);
  messageLog: IMessageLog | null = null;

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected messageLogService = inject(MessageLogService);
  protected messageLogFormService = inject(MessageLogFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MessageLogFormGroup = this.messageLogFormService.createMessageLogFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ messageLog }) => {
      this.messageLog = messageLog;
      if (messageLog) {
        this.updateForm(messageLog);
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
    const messageLog = this.messageLogFormService.getMessageLog(this.editForm);
    if (messageLog.id === null) {
      this.subscribeToSaveResponse(this.messageLogService.create(messageLog));
    } else {
      this.subscribeToSaveResponse(this.messageLogService.update(messageLog));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IMessageLog | null>): void {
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

  protected updateForm(messageLog: IMessageLog): void {
    this.messageLog = messageLog;
    this.messageLogFormService.resetForm(this.editForm, messageLog);
  }
}
