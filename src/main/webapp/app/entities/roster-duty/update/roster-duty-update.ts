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
import { IAnandKarajBooking } from 'app/entities/anand-karaj-booking/anand-karaj-booking.model';
import { IBooking } from 'app/entities/booking/booking.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IRosterDuty } from '../roster-duty.model';
import { RosterDutyService } from '../service/roster-duty.service';

import { RosterDutyFormGroup, RosterDutyFormService } from './roster-duty-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { BookingService } from 'app/entities/booking/service/booking.service';
import { AnandKarajBookingService } from 'app/entities/anand-karaj-booking/service/anand-karaj-booking.service';
import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { DutyStatus } from 'app/entities/enumerations/duty-status.model';
import { AttendanceStatus } from 'app/entities/enumerations/attendance-status.model';

@Component({
  selector: 'jhi-roster-duty-update',
  templateUrl: './roster-duty-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class RosterDutyUpdate implements OnInit {
  readonly isSaving = signal(false);
  rosterDuty: IRosterDuty | null = null;
  bookingCategoryValues = Object.keys(BookingCategory);
  dutyStatusValues = Object.keys(DutyStatus);
  attendanceStatusValues = Object.keys(AttendanceStatus);

  granthiSinghsSharedCollection = signal<IGranthiSingh[]>([]);
  bookingsSharedCollection = signal<IBooking[]>([]);
  anandKarajBookingsSharedCollection = signal<IAnandKarajBooking[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected rosterDutyService = inject(RosterDutyService);
  protected rosterDutyFormService = inject(RosterDutyFormService);
  protected granthiSinghService = inject(GranthiSinghService);
  protected bookingService = inject(BookingService);
  protected anandKarajBookingService = inject(AnandKarajBookingService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: RosterDutyFormGroup = this.rosterDutyFormService.createRosterDutyFormGroup();

  compareGranthiSingh = (o1: IGranthiSingh | null, o2: IGranthiSingh | null): boolean =>
    this.granthiSinghService.compareGranthiSingh(o1, o2);

  compareBooking = (o1: IBooking | null, o2: IBooking | null): boolean => this.bookingService.compareBooking(o1, o2);

  compareAnandKarajBooking = (o1: IAnandKarajBooking | null, o2: IAnandKarajBooking | null): boolean =>
    this.anandKarajBookingService.compareAnandKarajBooking(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ rosterDuty }) => {
      this.rosterDuty = rosterDuty;
      if (rosterDuty) {
        this.updateForm(rosterDuty);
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
    const rosterDuty = this.rosterDutyFormService.getRosterDuty(this.editForm);
    if (rosterDuty.id === null) {
      this.subscribeToSaveResponse(this.rosterDutyService.create(rosterDuty));
    } else {
      this.subscribeToSaveResponse(this.rosterDutyService.update(rosterDuty));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IRosterDuty | null>): void {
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

  protected updateForm(rosterDuty: IRosterDuty): void {
    this.rosterDuty = rosterDuty;
    this.rosterDutyFormService.resetForm(this.editForm, rosterDuty);

    this.granthiSinghsSharedCollection.update(granthiSinghs =>
      this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, rosterDuty.assignedGranthi),
    );
    this.bookingsSharedCollection.update(bookings =>
      this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, rosterDuty.booking),
    );
    this.anandKarajBookingsSharedCollection.update(anandKarajBookings =>
      this.anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing<IAnandKarajBooking>(
        anandKarajBookings,
        rosterDuty.anandKarajBooking,
      ),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.granthiSinghService
      .query()
      .pipe(map((res: HttpResponse<IGranthiSingh[]>) => res.body ?? []))
      .pipe(
        map((granthiSinghs: IGranthiSingh[]) =>
          this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, this.rosterDuty?.assignedGranthi),
        ),
      )
      .subscribe((granthiSinghs: IGranthiSingh[]) => this.granthiSinghsSharedCollection.set(granthiSinghs));

    this.bookingService
      .query()
      .pipe(map((res: HttpResponse<IBooking[]>) => res.body ?? []))
      .pipe(
        map((bookings: IBooking[]) => this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, this.rosterDuty?.booking)),
      )
      .subscribe((bookings: IBooking[]) => this.bookingsSharedCollection.set(bookings));

    this.anandKarajBookingService
      .query()
      .pipe(map((res: HttpResponse<IAnandKarajBooking[]>) => res.body ?? []))
      .pipe(
        map((anandKarajBookings: IAnandKarajBooking[]) =>
          this.anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing<IAnandKarajBooking>(
            anandKarajBookings,
            this.rosterDuty?.anandKarajBooking,
          ),
        ),
      )
      .subscribe((anandKarajBookings: IAnandKarajBooking[]) => this.anandKarajBookingsSharedCollection.set(anandKarajBookings));
  }
}
