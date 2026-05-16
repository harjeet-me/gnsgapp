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
import { BookingStatus } from 'app/entities/enumerations/booking-status.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { ILocation } from 'app/entities/location/location.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IAnandKarajBooking } from '../anand-karaj-booking.model';
import { AnandKarajBookingService } from '../service/anand-karaj-booking.service';

import { AnandKarajBookingFormGroup, AnandKarajBookingFormService } from './anand-karaj-booking-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { LocationService } from 'app/entities/location/service/location.service';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';

@Component({
  selector: 'jhi-anand-karaj-booking-update',
  templateUrl: './anand-karaj-booking-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class AnandKarajBookingUpdate implements OnInit {
  readonly isSaving = signal(false);
  anandKarajBooking: IAnandKarajBooking | null = null;
  bookingStatusValues = Object.keys(BookingStatus);

  locationsSharedCollection = signal<ILocation[]>([]);
  granthiSinghsSharedCollection = signal<IGranthiSingh[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected anandKarajBookingService = inject(AnandKarajBookingService);
  protected anandKarajBookingFormService = inject(AnandKarajBookingFormService);
  protected locationService = inject(LocationService);
  protected granthiSinghService = inject(GranthiSinghService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AnandKarajBookingFormGroup = this.anandKarajBookingFormService.createAnandKarajBookingFormGroup();

  compareLocation = (o1: ILocation | null, o2: ILocation | null): boolean => this.locationService.compareLocation(o1, o2);

  compareGranthiSingh = (o1: IGranthiSingh | null, o2: IGranthiSingh | null): boolean =>
    this.granthiSinghService.compareGranthiSingh(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ anandKarajBooking }) => {
      this.anandKarajBooking = anandKarajBooking;
      if (anandKarajBooking) {
        this.updateForm(anandKarajBooking);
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
    const anandKarajBooking = this.anandKarajBookingFormService.getAnandKarajBooking(this.editForm);
    if (anandKarajBooking.id === null) {
      this.subscribeToSaveResponse(this.anandKarajBookingService.create(anandKarajBooking));
    } else {
      this.subscribeToSaveResponse(this.anandKarajBookingService.update(anandKarajBooking));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IAnandKarajBooking | null>): void {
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

  protected updateForm(anandKarajBooking: IAnandKarajBooking): void {
    this.anandKarajBooking = anandKarajBooking;
    this.anandKarajBookingFormService.resetForm(this.editForm, anandKarajBooking);

    this.locationsSharedCollection.update(locations =>
      this.locationService.addLocationToCollectionIfMissing<ILocation>(locations, anandKarajBooking.location),
    );
    this.granthiSinghsSharedCollection.update(granthiSinghs =>
      this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, anandKarajBooking.assignedGranthi),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.locationService
      .query()
      .pipe(map((res: HttpResponse<ILocation[]>) => res.body ?? []))
      .pipe(
        map((locations: ILocation[]) =>
          this.locationService.addLocationToCollectionIfMissing<ILocation>(locations, this.anandKarajBooking?.location),
        ),
      )
      .subscribe((locations: ILocation[]) => this.locationsSharedCollection.set(locations));

    this.granthiSinghService
      .query()
      .pipe(map((res: HttpResponse<IGranthiSingh[]>) => res.body ?? []))
      .pipe(
        map((granthiSinghs: IGranthiSingh[]) =>
          this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(
            granthiSinghs,
            this.anandKarajBooking?.assignedGranthi,
          ),
        ),
      )
      .subscribe((granthiSinghs: IGranthiSingh[]) => this.granthiSinghsSharedCollection.set(granthiSinghs));
  }
}
