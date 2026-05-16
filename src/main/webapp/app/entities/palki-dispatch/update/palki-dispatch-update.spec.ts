import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IBooking } from 'app/entities/booking/booking.model';
import { BookingService } from 'app/entities/booking/service/booking.service';
import { IPalkiDispatch } from '../palki-dispatch.model';
import { PalkiDispatchService } from '../service/palki-dispatch.service';

import { PalkiDispatchFormService } from './palki-dispatch-form.service';
import { PalkiDispatchUpdate } from './palki-dispatch-update';

describe('PalkiDispatch Management Update Component', () => {
  let comp: PalkiDispatchUpdate;
  let fixture: ComponentFixture<PalkiDispatchUpdate>;
  let activatedRoute: ActivatedRoute;
  let palkiDispatchFormService: PalkiDispatchFormService;
  let palkiDispatchService: PalkiDispatchService;
  let bookingService: BookingService;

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

    fixture = TestBed.createComponent(PalkiDispatchUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    palkiDispatchFormService = TestBed.inject(PalkiDispatchFormService);
    palkiDispatchService = TestBed.inject(PalkiDispatchService);
    bookingService = TestBed.inject(BookingService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Booking query and add missing value', () => {
      const palkiDispatch: IPalkiDispatch = { id: 16062 };
      const booking: IBooking = { id: 1408 };
      palkiDispatch.booking = booking;

      const bookingCollection: IBooking[] = [{ id: 1408 }];
      vitest.spyOn(bookingService, 'query').mockReturnValue(of(new HttpResponse({ body: bookingCollection })));
      const additionalBookings = [booking];
      const expectedCollection: IBooking[] = [...additionalBookings, ...bookingCollection];
      vitest.spyOn(bookingService, 'addBookingToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ palkiDispatch });
      comp.ngOnInit();

      expect(bookingService.query).toHaveBeenCalled();
      expect(bookingService.addBookingToCollectionIfMissing).toHaveBeenCalledWith(
        bookingCollection,
        ...additionalBookings.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.bookingsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const palkiDispatch: IPalkiDispatch = { id: 16062 };
      const booking: IBooking = { id: 1408 };
      palkiDispatch.booking = booking;

      activatedRoute.data = of({ palkiDispatch });
      comp.ngOnInit();

      expect(comp.bookingsSharedCollection()).toContainEqual(booking);
      expect(comp.palkiDispatch).toEqual(palkiDispatch);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPalkiDispatch>();
      const palkiDispatch = { id: 10651 };
      vitest.spyOn(palkiDispatchFormService, 'getPalkiDispatch').mockReturnValue(palkiDispatch);
      vitest.spyOn(palkiDispatchService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ palkiDispatch });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(palkiDispatch);
      saveSubject.complete();

      // THEN
      expect(palkiDispatchFormService.getPalkiDispatch).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(palkiDispatchService.update).toHaveBeenCalledWith(expect.objectContaining(palkiDispatch));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPalkiDispatch>();
      const palkiDispatch = { id: 10651 };
      vitest.spyOn(palkiDispatchFormService, 'getPalkiDispatch').mockReturnValue({ id: null });
      vitest.spyOn(palkiDispatchService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ palkiDispatch: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(palkiDispatch);
      saveSubject.complete();

      // THEN
      expect(palkiDispatchFormService.getPalkiDispatch).toHaveBeenCalled();
      expect(palkiDispatchService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IPalkiDispatch>();
      const palkiDispatch = { id: 10651 };
      vitest.spyOn(palkiDispatchService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ palkiDispatch });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(palkiDispatchService.update).toHaveBeenCalled();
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
  });
});
