import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IProgramDefinition } from '../program-definition.model';
import { ProgramDefinitionService } from '../service/program-definition.service';

import { ProgramDefinitionFormGroup, ProgramDefinitionFormService } from './program-definition-form.service';

@Component({
  selector: 'jhi-program-definition-update',
  templateUrl: './program-definition-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class ProgramDefinitionUpdate implements OnInit {
  readonly isSaving = signal(false);
  programDefinition: IProgramDefinition | null = null;
  bookingCategoryValues = Object.keys(BookingCategory);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected programDefinitionService = inject(ProgramDefinitionService);
  protected programDefinitionFormService = inject(ProgramDefinitionFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ProgramDefinitionFormGroup = this.programDefinitionFormService.createProgramDefinitionFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ programDefinition }) => {
      this.programDefinition = programDefinition;
      if (programDefinition) {
        this.updateForm(programDefinition);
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
    const programDefinition = this.programDefinitionFormService.getProgramDefinition(this.editForm);
    if (programDefinition.id === null) {
      this.subscribeToSaveResponse(this.programDefinitionService.create(programDefinition));
    } else {
      this.subscribeToSaveResponse(this.programDefinitionService.update(programDefinition));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IProgramDefinition | null>): void {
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

  protected updateForm(programDefinition: IProgramDefinition): void {
    this.programDefinition = programDefinition;
    this.programDefinitionFormService.resetForm(this.editForm, programDefinition);
  }
}
