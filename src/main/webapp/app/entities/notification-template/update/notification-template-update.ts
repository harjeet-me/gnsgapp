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
import { INotificationTemplate } from '../notification-template.model';
import { NotificationTemplateService } from '../service/notification-template.service';

import { NotificationTemplateFormGroup, NotificationTemplateFormService } from './notification-template-form.service';

@Component({
  selector: 'jhi-notification-template-update',
  templateUrl: './notification-template-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class NotificationTemplateUpdate implements OnInit {
  readonly isSaving = signal(false);
  notificationTemplate: INotificationTemplate | null = null;

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected notificationTemplateService = inject(NotificationTemplateService);
  protected notificationTemplateFormService = inject(NotificationTemplateFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: NotificationTemplateFormGroup = this.notificationTemplateFormService.createNotificationTemplateFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ notificationTemplate }) => {
      this.notificationTemplate = notificationTemplate;
      if (notificationTemplate) {
        this.updateForm(notificationTemplate);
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
    const notificationTemplate = this.notificationTemplateFormService.getNotificationTemplate(this.editForm);
    if (notificationTemplate.id === null) {
      this.subscribeToSaveResponse(this.notificationTemplateService.create(notificationTemplate));
    } else {
      this.subscribeToSaveResponse(this.notificationTemplateService.update(notificationTemplate));
    }
  }

  protected subscribeToSaveResponse(result: Observable<INotificationTemplate | null>): void {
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

  protected updateForm(notificationTemplate: INotificationTemplate): void {
    this.notificationTemplate = notificationTemplate;
    this.notificationTemplateFormService.resetForm(this.editForm, notificationTemplate);
  }
}
