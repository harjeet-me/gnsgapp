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
import { UploadableMediaType } from 'app/entities/enumerations/uploadable-media-type.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IMediaArchive } from '../media-archive.model';
import { MediaArchiveService } from '../service/media-archive.service';

import { MediaArchiveFormGroup, MediaArchiveFormService } from './media-archive-form.service';

@Component({
  selector: 'jhi-media-archive-update',
  templateUrl: './media-archive-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class MediaArchiveUpdate implements OnInit {
  readonly isSaving = signal(false);
  mediaArchive: IMediaArchive | null = null;
  uploadableMediaTypeValues = Object.keys(UploadableMediaType);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected mediaArchiveService = inject(MediaArchiveService);
  protected mediaArchiveFormService = inject(MediaArchiveFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MediaArchiveFormGroup = this.mediaArchiveFormService.createMediaArchiveFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ mediaArchive }) => {
      this.mediaArchive = mediaArchive;
      if (mediaArchive) {
        this.updateForm(mediaArchive);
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
    const mediaArchive = this.mediaArchiveFormService.getMediaArchive(this.editForm);
    if (mediaArchive.id === null) {
      this.subscribeToSaveResponse(this.mediaArchiveService.create(mediaArchive));
    } else {
      this.subscribeToSaveResponse(this.mediaArchiveService.update(mediaArchive));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IMediaArchive | null>): void {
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

  protected updateForm(mediaArchive: IMediaArchive): void {
    this.mediaArchive = mediaArchive;
    this.mediaArchiveFormService.resetForm(this.editForm, mediaArchive);
  }
}
