import { HttpResponse } from '@angular/common/http';
import { Component, DestroyRef, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbInputDatepicker } from '@ng-bootstrap/ng-bootstrap/datepicker';
import { TranslateModule } from '@ngx-translate/core';
import dayjs from 'dayjs/esm';
import { Observable } from 'rxjs';
import { debounceTime, finalize, map } from 'rxjs/operators';

import { DATE_FORMAT, DATE_TIME_FORMAT } from 'app/config/input.constants';
import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { ILocation } from 'app/entities/location/location.model';
import { IProgramDefinition } from 'app/entities/program-definition/program-definition.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IBooking } from '../booking.model';
import { BookingService } from '../service/booking.service';

import { BookingFormGroup, BookingFormService } from './booking-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { ProgramDefinitionService } from 'app/entities/program-definition/service/program-definition.service';
import { LocationService } from 'app/entities/location/service/location.service';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { BookingCategory } from 'app/entities/enumerations/booking-category.model';
import { BookingStatus } from 'app/entities/enumerations/booking-status.model';

@Component({
  selector: 'jhi-booking-update',
  templateUrl: './booking-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class BookingUpdate implements OnInit {
  readonly isSaving = signal(false);
  readonly slotAvailabilityMessage = signal<string | null>(null);
  readonly dailyBookings = signal<IBooking[]>([]);
  readonly isLoadingDailyBookings = signal(false);
  readonly dailyBookingsMessage = signal('Select a booking date and location to view scheduled programs.');
  readonly hasDailyBookingsSelection = signal(false);
  booking: IBooking | null = null;
  bookingCategoryValues = Object.keys(BookingCategory);
  bookingStatusValues = Object.keys(BookingStatus);
  readonly bookingTimeSlots = Array.from({ length: 12 }, (_, index) => {
    const hour = index + 10;
    return {
      hour,
      label: dayjs().hour(hour).minute(0).format('h:mm A'),
    };
  });

  programDefinitionsSharedCollection = signal<IProgramDefinition[]>([]);
  locationsSharedCollection = signal<ILocation[]>([]);
  granthiSinghsSharedCollection = signal<IGranthiSingh[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected bookingService = inject(BookingService);
  protected bookingFormService = inject(BookingFormService);
  protected destroyRef = inject(DestroyRef);
  protected programDefinitionService = inject(ProgramDefinitionService);
  protected locationService = inject(LocationService);
  protected granthiSinghService = inject(GranthiSinghService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: BookingFormGroup = this.bookingFormService.createBookingFormGroup();

  compareProgramDefinition = (o1: IProgramDefinition | null, o2: IProgramDefinition | null): boolean =>
    this.programDefinitionService.compareProgramDefinition(o1, o2);

  compareLocation = (o1: ILocation | null, o2: ILocation | null): boolean => this.locationService.compareLocation(o1, o2);

  compareGranthiSingh = (o1: IGranthiSingh | null, o2: IGranthiSingh | null): boolean =>
    this.granthiSinghService.compareGranthiSingh(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ booking }) => {
      this.booking = booking;
      if (booking) {
        this.updateForm(booking);
      }

      this.loadRelationshipsOptions();
      this.syncTimeFieldsWithBookingDate();
      this.syncHiddenBookingFields();
      this.loadDailyBookingsForSelection();
    });

    this.editForm.valueChanges.pipe(debounceTime(250), takeUntilDestroyed(this.destroyRef)).subscribe(() => {
      this.syncTimeFieldsWithBookingDate();
      this.applyProgramSelectionDefaults();
      this.syncHiddenBookingFields();
      this.applySukhmaniSahibTimeSlot();
      this.loadDailyBookingsForSelection();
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
    this.syncTimeFieldsWithBookingDate();
    this.applyProgramSelectionDefaults();
    this.syncHiddenBookingFields();
    this.applySukhmaniSahibTimeSlot();
    this.isSaving.set(true);
    this.slotAvailabilityMessage.set(null);
    const booking = this.bookingFormService.getBooking(this.editForm);
    this.bookingService.isSlotAvailable(booking).subscribe({
      next: available => {
        if (!available) {
          this.onSlotUnavailable();
          this.onSaveFinalize();
          return;
        }

        if (booking.id === null) {
          this.subscribeToSaveResponse(this.bookingService.create(booking));
        } else {
          this.subscribeToSaveResponse(this.bookingService.update(booking));
        }
      },
      error: () => {
        this.onSaveError();
        this.onSaveFinalize();
      },
    });
  }

  protected subscribeToSaveResponse(result: Observable<IBooking | null>): void {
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

  protected onSlotUnavailable(): void {
    this.slotAvailabilityMessage.set('This location is already booked for the selected time slot.');
  }

  protected onSaveFinalize(): void {
    this.isSaving.set(false);
  }

  protected loadDailyBookingsForSelection(): void {
    const bookingDateValue = this.editForm.get('bookingDate')?.value;
    const bookingDate =
      bookingDateValue && dayjs.isDayjs(bookingDateValue) && bookingDateValue.isValid() ? bookingDateValue.format(DATE_FORMAT) : null;
    const locationId = this.selectedLocationId();

    this.hasDailyBookingsSelection.set(Boolean(bookingDate && locationId));

    if (!bookingDate || !locationId) {
      this.dailyBookings.set([]);
      this.dailyBookingsMessage.set('Select a booking date and location to view scheduled programs.');
      return;
    }

    this.isLoadingDailyBookings.set(true);
    this.bookingService
      .query({
        'bookingDate.equals': bookingDate,
        'locationId.equals': locationId,
        sort: ['startTime,asc'],
        size: 100,
      })
      .pipe(finalize(() => this.isLoadingDailyBookings.set(false)))
      .subscribe({
        next: response => {
          const currentId = this.editForm.get('id')?.value ?? null;
          const allBookings = response.body ?? [];
          const bookings = currentId ? allBookings.filter(b => b.id !== currentId) : allBookings;
          this.dailyBookings.set(bookings);
          this.dailyBookingsMessage.set(bookings.length ? '' : 'No programs are scheduled for this date and location.');
        },
        error: () => {
          this.dailyBookings.set([]);
          this.dailyBookingsMessage.set('Unable to load scheduled programs right now.');
        },
      });
  }

  protected formatBookingTime(booking: IBooking): string {
    return booking.startTime?.format('h:mm A') ?? 'Start time';
  }

  protected getBookingProgramName(booking: IBooking): string {
    return booking.programDefinition?.nameEnglish ?? booking.title ?? booking.referenceNo ?? 'Scheduled program';
  }

  protected timeSlotValue(hour: number): string {
    const bookingDate = this.normalizedBookingDate();
    return bookingDate.hour(hour).minute(0).second(0).millisecond(0).format(DATE_TIME_FORMAT);
  }

  protected syncTimeFieldsWithBookingDate(): void {
    const bookingDate = this.editForm.get('bookingDate')?.value;
    if (!bookingDate || !dayjs.isDayjs(bookingDate) || !bookingDate.isValid()) {
      return;
    }

    this.syncDatePart('startTime', bookingDate, 10);
    this.syncDatePart('endTime', bookingDate, 11);
  }

  protected syncDatePart(controlName: 'startTime' | 'endTime', bookingDate: dayjs.Dayjs, defaultHour: number): void {
    const control = this.editForm.get(controlName);
    const currentValue = control?.value;
    const currentDateTime = currentValue
      ? dayjs(currentValue, DATE_TIME_FORMAT)
      : bookingDate.hour(defaultHour).minute(0).second(0).millisecond(0);

    if (!currentDateTime.isValid()) {
      return;
    }

    const syncedDateTime = currentDateTime.year(bookingDate.year()).month(bookingDate.month()).date(bookingDate.date());
    const syncedValue = syncedDateTime.format(DATE_TIME_FORMAT);

    if (currentValue !== syncedValue) {
      control?.setValue(syncedValue, { emitEvent: false });
    }
  }

  protected selectedLocationId(): number | null {
    return (this.editForm.get('location')?.value as { id?: number } | null)?.id ?? null;
  }

  protected sameLocationBookings(): IBooking[] {
    const locId = this.selectedLocationId();
    if (!locId) return this.dailyBookings();
    return this.dailyBookings().filter(b => b.location?.id === locId);
  }

  protected otherLocationBookings(): IBooking[] {
    const locId = this.selectedLocationId();
    if (!locId) return [];
    return this.dailyBookings().filter(b => b.location?.id !== locId);
  }

  protected applySukhmaniSahibTimeSlot(): void {
    const category = this.editForm.get('category')?.value;
    const startTime = this.editForm.get('startTime')?.value;

    if (category !== BookingCategory.SUKHMANI_SAHIB || !startTime) {
      return;
    }

    const endTime = dayjs(startTime, DATE_TIME_FORMAT).add(2, 'hour').format(DATE_TIME_FORMAT);
    if (this.editForm.get('endTime')?.value !== endTime) {
      this.editForm.get('endTime')?.setValue(endTime, { emitEvent: false });
    }

    if (this.editForm.get('durationMinutes')?.value !== 120) {
      this.editForm.get('durationMinutes')?.setValue(120, { emitEvent: false });
    }
  }

  protected applyProgramSelectionDefaults(): void {
    const programDefinition = this.editForm.get('programDefinition')?.value as IProgramDefinition | null;
    if (!programDefinition) {
      return;
    }

    if (programDefinition.category && this.editForm.get('category')?.value !== programDefinition.category) {
      this.editForm.get('category')?.setValue(programDefinition.category, { emitEvent: false });
    }

    const currentDescription = this.editForm.get('externalRefNo')?.value;
    if (!currentDescription && programDefinition.nameEnglish) {
      this.editForm.get('externalRefNo')?.setValue(programDefinition.nameEnglish, { emitEvent: false });
    }

    if (
      programDefinition.defaultDurationMinutes &&
      this.editForm.get('durationMinutes')?.value !== programDefinition.defaultDurationMinutes
    ) {
      this.editForm.get('durationMinutes')?.setValue(programDefinition.defaultDurationMinutes, { emitEvent: false });
    }
  }

  protected syncHiddenBookingFields(): void {
    const bookingDate = this.editForm.get('bookingDate')?.value;
    const category = this.editForm.get('category')?.value;
    const contactPerson = this.editForm.get('contactPerson')?.value;
    const title = `${bookingDate && dayjs.isDayjs(bookingDate) && bookingDate.isValid() ? bookingDate.format('YYYYMMDD') : 'BOOKING'}_${category ?? 'PROGRAM'}`;

    if (this.editForm.get('title')?.value !== title) {
      this.editForm.get('title')?.setValue(title, { emitEvent: false });
    }

    const referenceNo = this.editForm.get('referenceNo')?.value;
    if (!referenceNo || !String(referenceNo).startsWith('BK-')) {
      this.editForm.get('referenceNo')?.setValue(this.buildBookingReference(), { emitEvent: false });
    }

    if (contactPerson && this.editForm.get('requesterName')?.value !== contactPerson) {
      this.editForm.get('requesterName')?.setValue(contactPerson, { emitEvent: false });
    }

    if (!this.editForm.get('status')?.value) {
      this.editForm.get('status')?.setValue(BookingStatus.CONFIRMED, { emitEvent: false });
    }
  }

  protected normalizedBookingDate(): dayjs.Dayjs {
    const bookingDate = this.editForm.get('bookingDate')?.value;
    if (bookingDate && dayjs.isDayjs(bookingDate) && bookingDate.isValid()) {
      return bookingDate;
    }

    return dayjs();
  }

  protected buildBookingReference(): string {
    const bookingDate = this.normalizedBookingDate().format('YYYYMMDD');
    const startTime = this.editForm.get('startTime')?.value;
    const startPart =
      startTime && dayjs(startTime, DATE_TIME_FORMAT).isValid() ? dayjs(startTime, DATE_TIME_FORMAT).format('HHmm') : '1000';
    const randomPart = Math.floor(1000 + Math.random() * 9000);

    return `BK-${bookingDate}-${startPart}-${randomPart}`;
  }

  protected updateForm(booking: IBooking): void {
    this.booking = booking;
    this.bookingFormService.resetForm(this.editForm, booking);

    this.programDefinitionsSharedCollection.update(programDefinitions =>
      this.programDefinitionService.addProgramDefinitionToCollectionIfMissing<IProgramDefinition>(
        programDefinitions,
        booking.programDefinition,
      ),
    );
    this.locationsSharedCollection.update(locations =>
      this.locationService.addLocationToCollectionIfMissing<ILocation>(locations, booking.location),
    );
    this.granthiSinghsSharedCollection.update(granthiSinghs =>
      this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, booking.assignedGranthi),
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
            this.booking?.programDefinition,
          ),
        ),
      )
      .subscribe((programDefinitions: IProgramDefinition[]) => this.programDefinitionsSharedCollection.set(programDefinitions));

    this.locationService
      .query()
      .pipe(map((res: HttpResponse<ILocation[]>) => res.body ?? []))
      .pipe(
        map((locations: ILocation[]) =>
          this.locationService.addLocationToCollectionIfMissing<ILocation>(locations, this.booking?.location),
        ),
      )
      .subscribe((locations: ILocation[]) => this.locationsSharedCollection.set(locations));

    this.granthiSinghService
      .query()
      .pipe(map((res: HttpResponse<IGranthiSingh[]>) => res.body ?? []))
      .pipe(
        map((granthiSinghs: IGranthiSingh[]) =>
          this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, this.booking?.assignedGranthi),
        ),
      )
      .subscribe((granthiSinghs: IGranthiSingh[]) => this.granthiSinghsSharedCollection.set(granthiSinghs));
  }
}
