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
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { IRosterDuty } from '../roster-duty.model';
import { RosterDutyService } from '../service/roster-duty.service';

import { RosterDutyFormService } from './roster-duty-form.service';
import { RosterDutyUpdate } from './roster-duty-update';

describe('RosterDuty Management Update Component', () => {
  let comp: RosterDutyUpdate;
  let fixture: ComponentFixture<RosterDutyUpdate>;
  let activatedRoute: ActivatedRoute;
  let rosterDutyFormService: RosterDutyFormService;
  let rosterDutyService: RosterDutyService;
  let granthiSinghService: GranthiSinghService;
  let bookingService: BookingService;
  let anandKarajBookingService: AnandKarajBookingService;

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

    fixture = TestBed.createComponent(RosterDutyUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    rosterDutyFormService = TestBed.inject(RosterDutyFormService);
    rosterDutyService = TestBed.inject(RosterDutyService);
    granthiSinghService = TestBed.inject(GranthiSinghService);
    bookingService = TestBed.inject(BookingService);
    anandKarajBookingService = TestBed.inject(AnandKarajBookingService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call GranthiSingh query and add missing value', () => {
      const rosterDuty: IRosterDuty = { id: 28477 };
      const assignedGranthi: IGranthiSingh = { id: 5935 };
      rosterDuty.assignedGranthi = assignedGranthi;

      const granthiSinghCollection: IGranthiSingh[] = [{ id: 5935 }];
      vitest.spyOn(granthiSinghService, 'query').mockReturnValue(of(new HttpResponse({ body: granthiSinghCollection })));
      const additionalGranthiSinghs = [assignedGranthi];
      const expectedCollection: IGranthiSingh[] = [...additionalGranthiSinghs, ...granthiSinghCollection];
      vitest.spyOn(granthiSinghService, 'addGranthiSinghToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ rosterDuty });
      comp.ngOnInit();

      expect(granthiSinghService.query).toHaveBeenCalled();
      expect(granthiSinghService.addGranthiSinghToCollectionIfMissing).toHaveBeenCalledWith(
        granthiSinghCollection,
        ...additionalGranthiSinghs.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.granthiSinghsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Booking query and add missing value', () => {
      const rosterDuty: IRosterDuty = { id: 28477 };
      const booking: IBooking = { id: 1408 };
      rosterDuty.booking = booking;

      const bookingCollection: IBooking[] = [{ id: 1408 }];
      vitest.spyOn(bookingService, 'query').mockReturnValue(of(new HttpResponse({ body: bookingCollection })));
      const additionalBookings = [booking];
      const expectedCollection: IBooking[] = [...additionalBookings, ...bookingCollection];
      vitest.spyOn(bookingService, 'addBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ rosterDuty });
      comp.ngOnInit();

      expect(bookingService.query).toHaveBeenCalled();
      expect(bookingService.addBookingToCollectionIfMissing).toHaveBeenCalledWith(
        bookingCollection,
        ...additionalBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.bookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call AnandKarajBooking query and add missing value', () => {
      const rosterDuty: IRosterDuty = { id: 28477 };
      const anandKarajBooking: IAnandKarajBooking = { id: 23185 };
      rosterDuty.anandKarajBooking = anandKarajBooking;

      const anandKarajBookingCollection: IAnandKarajBooking[] = [{ id: 23185 }];
      vitest.spyOn(anandKarajBookingService, 'query').mockReturnValue(of(new HttpResponse({ body: anandKarajBookingCollection })));
      const additionalAnandKarajBookings = [anandKarajBooking];
      const expectedCollection: IAnandKarajBooking[] = [...additionalAnandKarajBookings, ...anandKarajBookingCollection];
      vitest.spyOn(anandKarajBookingService, 'addAnandKarajBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ rosterDuty });
      comp.ngOnInit();

      expect(anandKarajBookingService.query).toHaveBeenCalled();
      expect(anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing).toHaveBeenCalledWith(
        anandKarajBookingCollection,
        ...additionalAnandKarajBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.anandKarajBookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const rosterDuty: IRosterDuty = { id: 28477 };
      const assignedGranthi: IGranthiSingh = { id: 5935 };
      rosterDuty.assignedGranthi = assignedGranthi;
      const booking: IBooking = { id: 1408 };
      rosterDuty.booking = booking;
      const anandKarajBooking: IAnandKarajBooking = { id: 23185 };
      rosterDuty.anandKarajBooking = anandKarajBooking;

      activatedRoute.data = of({ rosterDuty });
      comp.ngOnInit();

      expect(comp.granthiSinghsSharedCollection()).toContainEqual(assignedGranthi);
      expect(comp.bookingsSharedCollection()).toContainEqual(booking);
      expect(comp.anandKarajBookingsSharedCollection()).toContainEqual(anandKarajBooking);
      expect(comp.rosterDuty).toEqual(rosterDuty);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IRosterDuty>();
      const rosterDuty = { id: 24420 };
      vitest.spyOn(rosterDutyFormService, 'getRosterDuty').mockReturnValue(rosterDuty);
      vitest.spyOn(rosterDutyService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ rosterDuty });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(rosterDuty);
      saveSubject.complete();

      // THEN
      expect(rosterDutyFormService.getRosterDuty).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(rosterDutyService.update).toHaveBeenCalledWith(expect.objectContaining(rosterDuty));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IRosterDuty>();
      const rosterDuty = { id: 24420 };
      vitest.spyOn(rosterDutyFormService, 'getRosterDuty').mockReturnValue({ id: null });
      vitest.spyOn(rosterDutyService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ rosterDuty: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(rosterDuty);
      saveSubject.complete();

      // THEN
      expect(rosterDutyFormService.getRosterDuty).toHaveBeenCalled();
      expect(rosterDutyService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IRosterDuty>();
      const rosterDuty = { id: 24420 };
      vitest.spyOn(rosterDutyService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ rosterDuty });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(rosterDutyService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareGranthiSingh', () => {
      it('should forward to granthiSinghService', () => {
        const entity = { id: 5935 };
        const entity2 = { id: 21886 };
        vitest.spyOn(granthiSinghService, 'compareGranthiSingh');
        comp.compareGranthiSingh(entity, entity2);
        expect(granthiSinghService.compareGranthiSingh).toHaveBeenCalledWith(entity, entity2);
      });
    });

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
  });
});
