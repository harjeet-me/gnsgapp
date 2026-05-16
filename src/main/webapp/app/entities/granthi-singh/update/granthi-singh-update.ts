import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { GranthiSinghType } from 'app/entities/enumerations/granthi-singh-type.model';
import { RecordStatus } from 'app/entities/enumerations/record-status.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IGranthiSingh } from '../granthi-singh.model';
import { GranthiSinghService } from '../service/granthi-singh.service';

import { GranthiSinghFormGroup, GranthiSinghFormService } from './granthi-singh-form.service';

@Component({
  selector: 'jhi-granthi-singh-update',
  templateUrl: './granthi-singh-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class GranthiSinghUpdate implements OnInit {
  readonly isSaving = signal(false);
  granthiSingh: IGranthiSingh | null = null;
  granthiSinghTypeValues = Object.keys(GranthiSinghType);
  recordStatusValues = Object.keys(RecordStatus);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected granthiSinghService = inject(GranthiSinghService);
  protected granthiSinghFormService = inject(GranthiSinghFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: GranthiSinghFormGroup = this.granthiSinghFormService.createGranthiSinghFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ granthiSingh }) => {
      this.granthiSingh = granthiSingh;
      if (granthiSingh) {
        this.updateForm(granthiSingh);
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
    const granthiSingh = this.granthiSinghFormService.getGranthiSingh(this.editForm);
    if (granthiSingh.id === null) {
      this.subscribeToSaveResponse(this.granthiSinghService.create(granthiSingh));
    } else {
      this.subscribeToSaveResponse(this.granthiSinghService.update(granthiSingh));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IGranthiSingh | null>): void {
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

  protected updateForm(granthiSingh: IGranthiSingh): void {
    this.granthiSingh = granthiSingh;
    this.granthiSinghFormService.resetForm(this.editForm, granthiSingh);
  }
}
