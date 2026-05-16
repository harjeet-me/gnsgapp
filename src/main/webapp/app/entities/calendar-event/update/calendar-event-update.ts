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
import { IAnandKarajBooking } from 'app/entities/anand-karaj-booking/anand-karaj-booking.model';
import { AnandKarajBookingService } from 'app/entities/anand-karaj-booking/service/anand-karaj-booking.service';
import { IBooking } from 'app/entities/booking/booking.model';
import { BookingService } from 'app/entities/booking/service/booking.service';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { ICalendarEvent } from '../calendar-event.model';
import { CalendarEventService } from '../service/calendar-event.service';

import { CalendarEventFormGroup, CalendarEventFormService } from './calendar-event-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';
import { RosterDutyService } from 'app/entities/roster-duty/service/roster-duty.service';
import { CalendarEventType } from 'app/entities/enumerations/calendar-event-type.model';

@Component({
  selector: 'jhi-calendar-event-update',
  templateUrl: './calendar-event-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class CalendarEventUpdate implements OnInit {
  readonly isSaving = signal(false);
  calendarEvent: ICalendarEvent | null = null;
  calendarEventTypeValues = Object.keys(CalendarEventType);

  bookingsSharedCollection = signal<IBooking[]>([]);
  anandKarajBookingsSharedCollection = signal<IAnandKarajBooking[]>([]);
  rosterDutiesSharedCollection = signal<IRosterDuty[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected calendarEventService = inject(CalendarEventService);
  protected calendarEventFormService = inject(CalendarEventFormService);
  protected bookingService = inject(BookingService);
  protected anandKarajBookingService = inject(AnandKarajBookingService);
  protected rosterDutyService = inject(RosterDutyService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CalendarEventFormGroup = this.calendarEventFormService.createCalendarEventFormGroup();

  compareBooking = (o1: IBooking | null, o2: IBooking | null): boolean => this.bookingService.compareBooking(o1, o2);

  compareAnandKarajBooking = (o1: IAnandKarajBooking | null, o2: IAnandKarajBooking | null): boolean =>
    this.anandKarajBookingService.compareAnandKarajBooking(o1, o2);

  compareRosterDuty = (o1: IRosterDuty | null, o2: IRosterDuty | null): boolean => this.rosterDutyService.compareRosterDuty(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ calendarEvent }) => {
      this.calendarEvent = calendarEvent;
      if (calendarEvent) {
        this.updateForm(calendarEvent);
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
    const calendarEvent = this.calendarEventFormService.getCalendarEvent(this.editForm);
    if (calendarEvent.id === null) {
      this.subscribeToSaveResponse(this.calendarEventService.create(calendarEvent));
    } else {
      this.subscribeToSaveResponse(this.calendarEventService.update(calendarEvent));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ICalendarEvent | null>): void {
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

  protected updateForm(calendarEvent: ICalendarEvent): void {
    this.calendarEvent = calendarEvent;
    this.calendarEventFormService.resetForm(this.editForm, calendarEvent);

    this.bookingsSharedCollection.update(bookings =>
      this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, calendarEvent.booking),
    );
    this.anandKarajBookingsSharedCollection.update(anandKarajBookings =>
      this.anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing<IAnandKarajBooking>(
        anandKarajBookings,
        calendarEvent.anandKarajBooking,
      ),
    );
    this.rosterDutiesSharedCollection.update(rosterDuties =>
      this.rosterDutyService.addRosterDutyToCollectionIfMissing<IRosterDuty>(rosterDuties, calendarEvent.rosterDuty),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.bookingService
      .query()
      .pipe(map((res: HttpResponse<IBooking[]>) => res.body ?? []))
      .pipe(
        map((bookings: IBooking[]) => this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, this.calendarEvent?.booking)),
      )
      .subscribe((bookings: IBooking[]) => this.bookingsSharedCollection.set(bookings));

    this.anandKarajBookingService
      .query()
      .pipe(map((res: HttpResponse<IAnandKarajBooking[]>) => res.body ?? []))
      .pipe(
        map((anandKarajBookings: IAnandKarajBooking[]) =>
          this.anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing<IAnandKarajBooking>(
            anandKarajBookings,
            this.calendarEvent?.anandKarajBooking,
          ),
        ),
      )
      .subscribe((anandKarajBookings: IAnandKarajBooking[]) => this.anandKarajBookingsSharedCollection.set(anandKarajBookings));

    this.rosterDutyService
      .query()
      .pipe(map((res: HttpResponse<IRosterDuty[]>) => res.body ?? []))
      .pipe(
        map((rosterDuties: IRosterDuty[]) =>
          this.rosterDutyService.addRosterDutyToCollectionIfMissing<IRosterDuty>(rosterDuties, this.calendarEvent?.rosterDuty),
        ),
      )
      .subscribe((rosterDuties: IRosterDuty[]) => this.rosterDutiesSharedCollection.set(rosterDuties));
  }
}
