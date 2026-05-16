import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAnandKarajBooking } from 'app/entities/anand-karaj-booking/anand-karaj-booking.model';
import { AnandKarajBookingService } from 'app/entities/anand-karaj-booking/service/anand-karaj-booking.service';
import { IBooking } from 'app/entities/booking/booking.model';
import { BookingService } from 'app/entities/booking/service/booking.service';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';
import { RosterDutyService } from 'app/entities/roster-duty/service/roster-duty.service';
import { ICalendarEvent } from '../calendar-event.model';
import { CalendarEventService } from '../service/calendar-event.service';

import { CalendarEventFormService } from './calendar-event-form.service';
import { CalendarEventUpdate } from './calendar-event-update';

describe('CalendarEvent Management Update Component', () => {
  let comp: CalendarEventUpdate;
  let fixture: ComponentFixture<CalendarEventUpdate>;
  let activatedRoute: ActivatedRoute;
  let calendarEventFormService: CalendarEventFormService;
  let calendarEventService: CalendarEventService;
  let bookingService: BookingService;
  let anandKarajBookingService: AnandKarajBookingService;
  let rosterDutyService: RosterDutyService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(CalendarEventUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    calendarEventFormService = TestBed.inject(CalendarEventFormService);
    calendarEventService = TestBed.inject(CalendarEventService);
    bookingService = TestBed.inject(BookingService);
    anandKarajBookingService = TestBed.inject(AnandKarajBookingService);
    rosterDutyService = TestBed.inject(RosterDutyService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Booking query and add missing value', () => {
      const calendarEvent: ICalendarEvent = { id: 9443 };
      const booking: IBooking = { id: 1408 };
      calendarEvent.booking = booking;

      const bookingCollection: IBooking[] = [{ id: 1408 }];
      vitest.spyOn(bookingService, 'query').mockReturnValue(of(new HttpResponse({ body: bookingCollection })));
      const additionalBookings = [booking];
      const expectedCollection: IBooking[] = [...additionalBookings, ...bookingCollection];
      vitest.spyOn(bookingService, 'addBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ calendarEvent });
      comp.ngOnInit();

      expect(bookingService.query).toHaveBeenCalled();
      expect(bookingService.addBookingToCollectionIfMissing).toHaveBeenCalledWith(
        bookingCollection,
        ...additionalBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.bookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call AnandKarajBooking query and add missing value', () => {
      const calendarEvent: ICalendarEvent = { id: 9443 };
      const anandKarajBooking: IAnandKarajBooking = { id: 23185 };
      calendarEvent.anandKarajBooking = anandKarajBooking;

      const anandKarajBookingCollection: IAnandKarajBooking[] = [{ id: 23185 }];
      vitest.spyOn(anandKarajBookingService, 'query').mockReturnValue(of(new HttpResponse({ body: anandKarajBookingCollection })));
      const additionalAnandKarajBookings = [anandKarajBooking];
      const expectedCollection: IAnandKarajBooking[] = [...additionalAnandKarajBookings, ...anandKarajBookingCollection];
      vitest.spyOn(anandKarajBookingService, 'addAnandKarajBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ calendarEvent });
      comp.ngOnInit();

      expect(anandKarajBookingService.query).toHaveBeenCalled();
      expect(anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing).toHaveBeenCalledWith(
        anandKarajBookingCollection,
        ...additionalAnandKarajBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.anandKarajBookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call RosterDuty query and add missing value', () => {
      const calendarEvent: ICalendarEvent = { id: 9443 };
      const rosterDuty: IRosterDuty = { id: 24420 };
      calendarEvent.rosterDuty = rosterDuty;

      const rosterDutyCollection: IRosterDuty[] = [{ id: 24420 }];
      vitest.spyOn(rosterDutyService, 'query').mockReturnValue(of(new HttpResponse({ body: rosterDutyCollection })));
      const additionalRosterDuties = [rosterDuty];
      const expectedCollection: IRosterDuty[] = [...additionalRosterDuties, ...rosterDutyCollection];
      vitest.spyOn(rosterDutyService, 'addRosterDutyToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ calendarEvent });
      comp.ngOnInit();

      expect(rosterDutyService.query).toHaveBeenCalled();
      expect(rosterDutyService.addRosterDutyToCollectionIfMissing).toHaveBeenCalledWith(
        rosterDutyCollection,
        ...additionalRosterDuties.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.rosterDutiesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const calendarEvent: ICalendarEvent = { id: 9443 };
      const booking: IBooking = { id: 1408 };
      calendarEvent.booking = booking;
      const anandKarajBooking: IAnandKarajBooking = { id: 23185 };
      calendarEvent.anandKarajBooking = anandKarajBooking;
      const rosterDuty: IRosterDuty = { id: 24420 };
      calendarEvent.rosterDuty = rosterDuty;

      activatedRoute.data = of({ calendarEvent });
      comp.ngOnInit();

      expect(comp.bookingsSharedCollection()).toContainEqual(booking);
      expect(comp.anandKarajBookingsSharedCollection()).toContainEqual(anandKarajBooking);
      expect(comp.rosterDutiesSharedCollection()).toContainEqual(rosterDuty);
      expect(comp.calendarEvent).toEqual(calendarEvent);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICalendarEvent>();
      const calendarEvent = { id: 4390 };
      vitest.spyOn(calendarEventFormService, 'getCalendarEvent').mockReturnValue(calendarEvent);
      vitest.spyOn(calendarEventService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ calendarEvent });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(calendarEvent);
      saveSubject.complete();

      // THEN
      expect(calendarEventFormService.getCalendarEvent).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(calendarEventService.update).toHaveBeenCalledWith(expect.objectContaining(calendarEvent));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICalendarEvent>();
      const calendarEvent = { id: 4390 };
      vitest.spyOn(calendarEventFormService, 'getCalendarEvent').mockReturnValue({ id: null });
      vitest.spyOn(calendarEventService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ calendarEvent: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(calendarEvent);
      saveSubject.complete();

      // THEN
      expect(calendarEventFormService.getCalendarEvent).toHaveBeenCalled();
      expect(calendarEventService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ICalendarEvent>();
      const calendarEvent = { id: 4390 };
      vitest.spyOn(calendarEventService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ calendarEvent });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(calendarEventService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareBooking', () => {
      it('should forward to bookingService', () => {
        const entity = { id: 1408 };
        const entity2 = { id: 4697 };
        vitest.spyOn(bookingService, 'compareBooking');
        comp.compareBooking(entity, entity2);
        expect(bookingService.compareBooking).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAnandKarajBooking', () => {
      it('should forward to anandKarajBookingService', () => {
        const entity = { id: 23185 };
        const entity2 = { id: 10268 };
        vitest.spyOn(anandKarajBookingService, 'compareAnandKarajBooking');
        comp.compareAnandKarajBooking(entity, entity2);
        expect(anandKarajBookingService.compareAnandKarajBooking).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareRosterDuty', () => {
      it('should forward to rosterDutyService', () => {
        const entity = { id: 24420 };
        const entity2 = { id: 28477 };
        vitest.spyOn(rosterDutyService, 'compareRosterDuty');
        comp.compareRosterDuty(entity, entity2);
        expect(rosterDutyService.compareRosterDuty).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
