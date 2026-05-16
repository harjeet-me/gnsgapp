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
import { VolunteerDutyService } from '../service/volunteer-duty.service';
import { IVolunteerDuty } from '../volunteer-duty.model';

import { VolunteerDutyFormService } from './volunteer-duty-form.service';
import { VolunteerDutyUpdate } from './volunteer-duty-update';

describe('VolunteerDuty Management Update Component', () => {
  let comp: VolunteerDutyUpdate;
  let fixture: ComponentFixture<VolunteerDutyUpdate>;
  let activatedRoute: ActivatedRoute;
  let volunteerDutyFormService: VolunteerDutyFormService;
  let volunteerDutyService: VolunteerDutyService;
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

    fixture = TestBed.createComponent(VolunteerDutyUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    volunteerDutyFormService = TestBed.inject(VolunteerDutyFormService);
    volunteerDutyService = TestBed.inject(VolunteerDutyService);
    bookingService = TestBed.inject(BookingService);
    anandKarajBookingService = TestBed.inject(AnandKarajBookingService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Booking query and add missing value', () => {
      const volunteerDuty: IVolunteerDuty = { id: 4681 };
      const booking: IBooking = { id: 1408 };
      volunteerDuty.booking = booking;

      const bookingCollection: IBooking[] = [{ id: 1408 }];
      vitest.spyOn(bookingService, 'query').mockReturnValue(of(new HttpResponse({ body: bookingCollection })));
      const additionalBookings = [booking];
      const expectedCollection: IBooking[] = [...additionalBookings, ...bookingCollection];
      vitest.spyOn(bookingService, 'addBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ volunteerDuty });
      comp.ngOnInit();

      expect(bookingService.query).toHaveBeenCalled();
      expect(bookingService.addBookingToCollectionIfMissing).toHaveBeenCalledWith(
        bookingCollection,
        ...additionalBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.bookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call AnandKarajBooking query and add missing value', () => {
      const volunteerDuty: IVolunteerDuty = { id: 4681 };
      const anandKarajBooking: IAnandKarajBooking = { id: 23185 };
      volunteerDuty.anandKarajBooking = anandKarajBooking;

      const anandKarajBookingCollection: IAnandKarajBooking[] = [{ id: 23185 }];
      vitest.spyOn(anandKarajBookingService, 'query').mockReturnValue(of(new HttpResponse({ body: anandKarajBookingCollection })));
      const additionalAnandKarajBookings = [anandKarajBooking];
      const expectedCollection: IAnandKarajBooking[] = [...additionalAnandKarajBookings, ...anandKarajBookingCollection];
      vitest.spyOn(anandKarajBookingService, 'addAnandKarajBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ volunteerDuty });
      comp.ngOnInit();

      expect(anandKarajBookingService.query).toHaveBeenCalled();
      expect(anandKarajBookingService.addAnandKarajBookingToCollectionIfMissing).toHaveBeenCalledWith(
        anandKarajBookingCollection,
        ...additionalAnandKarajBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.anandKarajBookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const volunteerDuty: IVolunteerDuty = { id: 4681 };
      const booking: IBooking = { id: 1408 };
      volunteerDuty.booking = booking;
      const anandKarajBooking: IAnandKarajBooking = { id: 23185 };
      volunteerDuty.anandKarajBooking = anandKarajBooking;

      activatedRoute.data = of({ volunteerDuty });
      comp.ngOnInit();

      expect(comp.bookingsSharedCollection()).toContainEqual(booking);
      expect(comp.anandKarajBookingsSharedCollection()).toContainEqual(anandKarajBooking);
      expect(comp.volunteerDuty).toEqual(volunteerDuty);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IVolunteerDuty>();
      const volunteerDuty = { id: 17268 };
      vitest.spyOn(volunteerDutyFormService, 'getVolunteerDuty').mockReturnValue(volunteerDuty);
      vitest.spyOn(volunteerDutyService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ volunteerDuty });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(volunteerDuty);
      saveSubject.complete();

      // THEN
      expect(volunteerDutyFormService.getVolunteerDuty).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(volunteerDutyService.update).toHaveBeenCalledWith(expect.objectContaining(volunteerDuty));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IVolunteerDuty>();
      const volunteerDuty = { id: 17268 };
      vitest.spyOn(volunteerDutyFormService, 'getVolunteerDuty').mockReturnValue({ id: null });
      vitest.spyOn(volunteerDutyService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ volunteerDuty: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(volunteerDuty);
      saveSubject.complete();

      // THEN
      expect(volunteerDutyFormService.getVolunteerDuty).toHaveBeenCalled();
      expect(volunteerDutyService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IVolunteerDuty>();
      const volunteerDuty = { id: 17268 };
      vitest.spyOn(volunteerDutyService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ volunteerDuty });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(volunteerDutyService.update).toHaveBeenCalled();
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
  });
});
