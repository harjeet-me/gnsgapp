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
import { AnandKarajBookingService } from 'app/entities/anand-karaj-booking/service/anand-karaj-booking.service';
import { IBooking } from 'app/entities/booking/booking.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { VolunteerDutyService } from '../service/volunteer-duty.service';
import { IVolunteerDuty } from '../volunteer-duty.model';

import { VolunteerDutyFormGroup, VolunteerDutyFormService } from './volunteer-duty-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { BookingService } from 'app/entities/booking/service/booking.service';
import { VolunteerStatus } from 'app/entities/enumerations/volunteer-status.model';

@Component({
  selector: 'jhi-volunteer-duty-update',
  templateUrl: './volunteer-duty-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class VolunteerDutyUpdate implements OnInit {
  readonly isSaving = signal(false);
  volunteerDuty: IVolunteerDuty | null = null;
  volunteerStatusValues = Object.keys(VolunteerStatus);

  bookingsSharedCollection = signal<IBooking[]>([]);
  anandKarajBookingsSharedCollection = signal<IAnandKarajBooking[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected volunteerDutyService = inject(VolunteerDutyService);
  protected volunteerDutyFormService = inject(VolunteerDutyFormService);
  protected bookingService = inject(BookingService);
  protected anandKarajBookingService = inject(AnandKarajBookingService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: VolunteerDutyFormGroup = this.volunteerDutyFormService.createVolunteerDutyFormGroup();

  compareBooking = (o1: IBooking | null, o2: IBooking | null): boolean => this.bookingService.compareBooking(o1, o2);

  compareAnandKarajBooking = (o1: IAnandKarajBooking | null, o2: IAnandKarajBooking | null): boolean =>
    this.anandKarajBookingService.compareAnandKarajBooking(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ volunteerDuty }) => {
      this.volunteerDuty = volunteerDuty;
      if (volunteerDuty) {
        this.updateForm(volunteerDuty);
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
    const volunteerDuty = this.volunteerDutyFormService.getVolunteerDuty(this.editForm);
    if (volunteerDuty.id === null) {
      this.subscribeToSaveResponse(this.volunteerDutyService.create(volunteerDuty));
    } else {
      this.subscribeToSaveResponse(this.volunteerDutyService.update(volunteerDuty));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IVolunteerDuty | null>): void {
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

  protected updateForm(volunteerDuty: IVolunteerDuty): void {
    this.volunteerDuty = volunteerDuty;
    this.volunteerDutyFormService.resetForm(this.editForm, volunteerDuty);

    this.bookingsSharedCollection.update(bookings =>
      this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, volunteerDuty.booking),
    );
    this.anandKarajBookingsSharedCollection.update(anandKarajBookings =>
      this.anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing<IAnandKarajBooking>(
        anandKarajBookings,
        volunteerDuty.anandKarajBooking,
      ),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.bookingService
      .query()
      .pipe(map((res: HttpResponse<IBooking[]>) => res.body ?? []))
      .pipe(
        map((bookings: IBooking[]) => this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, this.volunteerDuty?.booking)),
      )
      .subscribe((bookings: IBooking[]) => this.bookingsSharedCollection.set(bookings));

    this.anandKarajBookingService
      .query()
      .pipe(map((res: HttpResponse<IAnandKarajBooking[]>) => res.body ?? []))
      .pipe(
        map((anandKarajBookings: IAnandKarajBooking[]) =>
          this.anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing<IAnandKarajBooking>(
            anandKarajBookings,
            this.volunteerDuty?.anandKarajBooking,
          ),
        ),
      )
      .subscribe((anandKarajBookings: IAnandKarajBooking[]) => this.anandKarajBookingsSharedCollection.set(anandKarajBookings));
  }
}
