import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { ILocation } from 'app/entities/location/location.model';
import { LocationService } from 'app/entities/location/service/location.service';
import { IAnandKarajBooking } from '../anand-karaj-booking.model';
import { AnandKarajBookingService } from '../service/anand-karaj-booking.service';

import { AnandKarajBookingFormService } from './anand-karaj-booking-form.service';
import { AnandKarajBookingUpdate } from './anand-karaj-booking-update';

describe('AnandKarajBooking Management Update Component', () => {
  let comp: AnandKarajBookingUpdate;
  let fixture: ComponentFixture<AnandKarajBookingUpdate>;
  let activatedRoute: ActivatedRoute;
  let anandKarajBookingFormService: AnandKarajBookingFormService;
  let anandKarajBookingService: AnandKarajBookingService;
  let locationService: LocationService;
  let granthiSinghService: GranthiSinghService;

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

    fixture = TestBed.createComponent(AnandKarajBookingUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    anandKarajBookingFormService = TestBed.inject(AnandKarajBookingFormService);
    anandKarajBookingService = TestBed.inject(AnandKarajBookingService);
    locationService = TestBed.inject(LocationService);
    granthiSinghService = TestBed.inject(GranthiSinghService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Location query and add missing value', () => {
      const anandKarajBooking: IAnandKarajBooking = { id: 10268 };
      const location: ILocation = { id: 8454 };
      anandKarajBooking.location = location;

      const locationCollection: ILocation[] = [{ id: 8454 }];
      vitest.spyOn(locationService, 'query').mockReturnValue(of(new HttpResponse({ body: locationCollection })));
      const additionalLocations = [location];
      const expectedCollection: ILocation[] = [...additionalLocations, ...locationCollection];
      vitest.spyOn(locationService, 'addLocationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ anandKarajBooking });
      comp.ngOnInit();

      expect(locationService.query).toHaveBeenCalled();
      expect(locationService.addLocationToCollectionIfMissing).toHaveBeenCalledWith(
        locationCollection,
        ...additionalLocations.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.locationsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call GranthiSingh query and add missing value', () => {
      const anandKarajBooking: IAnandKarajBooking = { id: 10268 };
      const assignedGranthi: IGranthiSingh = { id: 5935 };
      anandKarajBooking.assignedGranthi = assignedGranthi;

      const granthiSinghCollection: IGranthiSingh[] = [{ id: 5935 }];
      vitest.spyOn(granthiSinghService, 'query').mockReturnValue(of(new HttpResponse({ body: granthiSinghCollection })));
      const additionalGranthiSinghs = [assignedGranthi];
      const expectedCollection: IGranthiSingh[] = [...additionalGranthiSinghs, ...granthiSinghCollection];
      vitest.spyOn(granthiSinghService, 'addGranthiSinghToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ anandKarajBooking });
      comp.ngOnInit();

      expect(granthiSinghService.query).toHaveBeenCalled();
      expect(granthiSinghService.addGranthiSinghToCollectionIfMissing).toHaveBeenCalledWith(
        granthiSinghCollection,
        ...additionalGranthiSinghs.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.granthiSinghsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const anandKarajBooking: IAnandKarajBooking = { id: 10268 };
      const location: ILocation = { id: 8454 };
      anandKarajBooking.location = location;
      const assignedGranthi: IGranthiSingh = { id: 5935 };
      anandKarajBooking.assignedGranthi = assignedGranthi;

      activatedRoute.data = of({ anandKarajBooking });
      comp.ngOnInit();

      expect(comp.locationsSharedCollection()).toContainEqual(location);
      expect(comp.granthiSinghsSharedCollection()).toContainEqual(assignedGranthi);
      expect(comp.anandKarajBooking).toEqual(anandKarajBooking);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAnandKarajBooking>();
      const anandKarajBooking = { id: 23185 };
      vitest.spyOn(anandKarajBookingFormService, 'getAnandKarajBooking').mockReturnValue(anandKarajBooking);
      vitest.spyOn(anandKarajBookingService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ anandKarajBooking });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(anandKarajBooking);
      saveSubject.complete();

      // THEN
      expect(anandKarajBookingFormService.getAnandKarajBooking).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(anandKarajBookingService.update).toHaveBeenCalledWith(expect.objectContaining(anandKarajBooking));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAnandKarajBooking>();
      const anandKarajBooking = { id: 23185 };
      vitest.spyOn(anandKarajBookingFormService, 'getAnandKarajBooking').mockReturnValue({ id: null });
      vitest.spyOn(anandKarajBookingService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ anandKarajBooking: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(anandKarajBooking);
      saveSubject.complete();

      // THEN
      expect(anandKarajBookingFormService.getAnandKarajBooking).toHaveBeenCalled();
      expect(anandKarajBookingService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IAnandKarajBooking>();
      const anandKarajBooking = { id: 23185 };
      vitest.spyOn(anandKarajBookingService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ anandKarajBooking });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(anandKarajBookingService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareLocation', () => {
      it('should forward to locationService', () => {
        const entity = { id: 8454 };
        const entity2 = { id: 13013 };
        vitest.spyOn(locationService, 'compareLocation');
        comp.compareLocation(entity, entity2);
        expect(locationService.compareLocation).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareGranthiSingh', () => {
      it('should forward to granthiSinghService', () => {
        const entity = { id: 5935 };
        const entity2 = { id: 21886 };
        vitest.spyOn(granthiSinghService, 'compareGranthiSingh');
        comp.compareGranthiSingh(entity, entity2);
        expect(granthiSinghService.compareGranthiSingh).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
