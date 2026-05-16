import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbInputDatepicker } from '@ng-bootstrap/ng-bootstrap/datepicker';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { ILocation } from 'app/entities/location/location.model';
import { IProgramDefinition } from 'app/entities/program-definition/program-definition.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IRecurringProgram } from '../recurring-program.model';
import { RecurringProgramService } from '../service/recurring-program.service';

import { RecurringProgramFormGroup, RecurringProgramFormService } from './recurring-program-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { ProgramDefinitionService } from 'app/entities/program-definition/service/program-definition.service';
import { LocationService } from 'app/entities/location/service/location.service';
import { RecurrenceFrequency } from 'app/entities/enumerations/recurrence-frequency.model';

@Component({
  selector: 'jhi-recurring-program-update',
  templateUrl: './recurring-program-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class RecurringProgramUpdate implements OnInit {
  readonly isSaving = signal(false);
  recurringProgram: IRecurringProgram | null = null;
  bookingCategoryValues = Object.keys(BookingCategory);
  recurrenceFrequencyValues = Object.keys(RecurrenceFrequency);

  programDefinitionsSharedCollection = signal<IProgramDefinition[]>([]);
  locationsSharedCollection = signal<ILocation[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected recurringProgramService = inject(RecurringProgramService);
  protected recurringProgramFormService = inject(RecurringProgramFormService);
  protected programDefinitionService = inject(ProgramDefinitionService);
  protected locationService = inject(LocationService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: RecurringProgramFormGroup = this.recurringProgramFormService.createRecurringProgramFormGroup();

  compareProgramDefinition = (o1: IProgramDefinition | null, o2: IProgramDefinition | null): boolean =>
    this.programDefinitionService.compareProgramDefinition(o1, o2);

  compareLocation = (o1: ILocation | null, o2: ILocation | null): boolean => this.locationService.compareLocation(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recurringProgram }) => {
      this.recurringProgram = recurringProgram;
      if (recurringProgram) {
        this.updateForm(recurringProgram);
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
    const recurringProgram = this.recurringProgramFormService.getRecurringProgram(this.editForm);
    if (recurringProgram.id === null) {
      this.subscribeToSaveResponse(this.recurringProgramService.create(recurringProgram));
    } else {
      this.subscribeToSaveResponse(this.recurringProgramService.update(recurringProgram));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IRecurringProgram | null>): void {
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

  protected updateForm(recurringProgram: IRecurringProgram): void {
    this.recurringProgram = recurringProgram;
    this.recurringProgramFormService.resetForm(this.editForm, recurringProgram);

    this.programDefinitionsSharedCollection.update(programDefinitions =>
      this.programDefinitionService.addProgramDefinitionToCollectionIfMissing<IProgramDefinition>(
        programDefinitions,
        recurringProgram.programDefinition,
      ),
    );
    this.locationsSharedCollection.update(locations =>
      this.locationService.addLocationToCollectionIfMissing<ILocation>(locations, recurringProgram.location),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.programDefinitionService
      .query()
      .pipe(map((res: HttpResponse<IProgramDefinition[]>) => res.body ?? []))
      .pipe(
        map((programDefinitions: IProgramDefinition[]) =>
          this.programDefinitionService.addProgramDefinitionToCollectionIfMissing<IProgramDefinition>(
            programDefinitions,
            this.recurringProgram?.programDefinition,
          ),
        ),
      )
      .subscribe((programDefinitions: IProgramDefinition[]) => this.programDefinitionsSharedCollection.set(programDefinitions));

    this.locationService
      .query()
      .pipe(map((res: HttpResponse<ILocation[]>) => res.body ?? []))
      .pipe(
        map((locations: ILocation[]) =>
          this.locationService.addLocationToCollectionIfMissing<ILocation>(locations, this.recurringProgram?.location),
        ),
      )
      .subscribe((locations: ILocation[]) => this.locationsSharedCollection.set(locations));
  }
}
