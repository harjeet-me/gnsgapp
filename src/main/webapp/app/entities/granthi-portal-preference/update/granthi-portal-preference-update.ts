import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IGranthiPortalPreference } from '../granthi-portal-preference.model';
import { GranthiPortalPreferenceService } from '../service/granthi-portal-preference.service';

import { GranthiPortalPreferenceFormGroup, GranthiPortalPreferenceFormService } from './granthi-portal-preference-form.service';

@Component({
  selector: 'jhi-granthi-portal-preference-update',
  templateUrl: './granthi-portal-preference-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class GranthiPortalPreferenceUpdate implements OnInit {
  readonly isSaving = signal(false);
  granthiPortalPreference: IGranthiPortalPreference | null = null;

  granthiSinghsSharedCollection = signal<IGranthiSingh[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected granthiPortalPreferenceService = inject(GranthiPortalPreferenceService);
  protected granthiPortalPreferenceFormService = inject(GranthiPortalPreferenceFormService);
  protected granthiSinghService = inject(GranthiSinghService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: GranthiPortalPreferenceFormGroup = this.granthiPortalPreferenceFormService.createGranthiPortalPreferenceFormGroup();

  compareGranthiSingh = (o1: IGranthiSingh | null, o2: IGranthiSingh | null): boolean =>
    this.granthiSinghService.compareGranthiSingh(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ granthiPortalPreference }) => {
      this.granthiPortalPreference = granthiPortalPreference;
      if (granthiPortalPreference) {
        this.updateForm(granthiPortalPreference);
      }

      this.loadRelationshipsOptions();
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
    const granthiPortalPreference = this.granthiPortalPreferenceFormService.getGranthiPortalPreference(this.editForm);
    if (granthiPortalPreference.id === null) {
      this.subscribeToSaveResponse(this.granthiPortalPreferenceService.create(granthiPortalPreference));
    } else {
      this.subscribeToSaveResponse(this.granthiPortalPreferenceService.update(granthiPortalPreference));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IGranthiPortalPreference | null>): void {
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

  protected updateForm(granthiPortalPreference: IGranthiPortalPreference): void {
    this.granthiPortalPreference = granthiPortalPreference;
    this.granthiPortalPreferenceFormService.resetForm(this.editForm, granthiPortalPreference);

    this.granthiSinghsSharedCollection.update(granthiSinghs =>
      this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, granthiPortalPreference.granthi),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.granthiSinghService
      .query()
      .pipe(map((res: HttpResponse<IGranthiSingh[]>) => res.body ?? []))
      .pipe(
        map((granthiSinghs: IGranthiSingh[]) =>
          this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(
            granthiSinghs,
            this.granthiPortalPreference?.granthi,
          ),
        ),
      )
      .subscribe((granthiSinghs: IGranthiSingh[]) => this.granthiSinghsSharedCollection.set(granthiSinghs));
  }
}
