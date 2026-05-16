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
import { IAuditEvent } from '../audit-event.model';
import { AuditEventService } from '../service/audit-event.service';

import { AuditEventFormGroup, AuditEventFormService } from './audit-event-form.service';

@Component({
  selector: 'jhi-audit-event-update',
  templateUrl: './audit-event-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class AuditEventUpdate implements OnInit {
  readonly isSaving = signal(false);
  auditEvent: IAuditEvent | null = null;

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected auditEventService = inject(AuditEventService);
  protected auditEventFormService = inject(AuditEventFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AuditEventFormGroup = this.auditEventFormService.createAuditEventFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ auditEvent }) => {
      this.auditEvent = auditEvent;
      if (auditEvent) {
        this.updateForm(auditEvent);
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
    const auditEvent = this.auditEventFormService.getAuditEvent(this.editForm);
    if (auditEvent.id === null) {
      this.subscribeToSaveResponse(this.auditEventService.create(auditEvent));
    } else {
      this.subscribeToSaveResponse(this.auditEventService.update(auditEvent));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IAuditEvent | null>): void {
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

  protected updateForm(auditEvent: IAuditEvent): void {
    this.auditEvent = auditEvent;
    this.auditEventFormService.resetForm(this.editForm, auditEvent);
  }
}
