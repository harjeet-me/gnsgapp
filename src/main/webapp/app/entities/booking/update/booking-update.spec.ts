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
import { IProgramDefinition } from 'app/entities/program-definition/program-definition.model';
import { ProgramDefinitionService } from 'app/entities/program-definition/service/program-definition.service';
import { IBooking } from '../booking.model';
import { BookingService } from '../service/booking.service';

import { BookingFormService } from './booking-form.service';
import { BookingUpdate } from './booking-update';

describe('Booking Management Update Component', () => {
  let comp: BookingUpdate;
  let fixture: ComponentFixture<BookingUpdate>;
  let activatedRoute: ActivatedRoute;
  let bookingFormService: BookingFormService;
  let bookingService: BookingService;
  let programDefinitionService: ProgramDefinitionService;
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

    fixture = TestBed.createComponent(BookingUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    bookingFormService = TestBed.inject(BookingFormService);
    bookingService = TestBed.inject(BookingService);
    programDefinitionService = TestBed.inject(ProgramDefinitionService);
    locationService = TestBed.inject(LocationService);
    granthiSinghService = TestBed.inject(GranthiSinghService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call ProgramDefinition query and add missing value', () => {
      const booking: IBooking = { id: 4697 };
      const programDefinition: IProgramDefinition = { id: 21350 };
      booking.programDefinition = programDefinition;

      const programDefinitionCollection: IProgramDefinition[] = [{ id: 21350 }];
      vitest.spyOn(programDefinitionService, 'query').mockReturnValue(of(new HttpResponse({ body: programDefinitionCollection })));
      const additionalProgramDefinitions = [programDefinition];
      const expectedCollection: IProgramDefinition[] = [...additionalProgramDefinitions, ...programDefinitionCollection];
      vitest.spyOn(programDefinitionService, 'addProgramDefinitionToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ booking });
      comp.ngOnInit();

      expect(programDefinitionService.query).toHaveBeenCalled();
      expect(programDefinitionService.addProgramDefinitionToCollectionIfMissing).toHaveBeenCalledWith(
        programDefinitionCollection,
        ...additionalProgramDefinitions.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.programDefinitionsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Location query and add missing value', () => {
      const booking: IBooking = { id: 4697 };
      const location: ILocation = { id: 8454 };
      booking.location = location;

      const locationCollection: ILocation[] = [{ id: 8454 }];
      vitest.spyOn(locationService, 'query').mockReturnValue(of(new HttpResponse({ body: locationCollection })));
      const additionalLocations = [location];
      const expectedCollection: ILocation[] = [...additionalLocations, ...locationCollection];
      vitest.spyOn(locationService, 'addLocationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ booking });
      comp.ngOnInit();

      expect(locationService.query).toHaveBeenCalled();
      expect(locationService.addLocationToCollectionIfMissing).toHaveBeenCalledWith(
        locationCollection,
        ...additionalLocations.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.locationsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call GranthiSingh query and add missing value', () => {
      const booking: IBooking = { id: 4697 };
      const assignedGranthi: IGranthiSingh = { id: 5935 };
      booking.assignedGranthi = assignedGranthi;

      const granthiSinghCollection: IGranthiSingh[] = [{ id: 5935 }];
      vitest.spyOn(granthiSinghService, 'query').mockReturnValue(of(new HttpResponse({ body: granthiSinghCollection })));
      const additionalGranthiSinghs = [assignedGranthi];
      const expectedCollection: IGranthiSingh[] = [...additionalGranthiSinghs, ...granthiSinghCollection];
      vitest.spyOn(granthiSinghService, 'addGranthiSinghToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ booking });
      comp.ngOnInit();

      expect(granthiSinghService.query).toHaveBeenCalled();
      expect(granthiSinghService.addGranthiSinghToCollectionIfMissing).toHaveBeenCalledWith(
        granthiSinghCollection,
        ...additionalGranthiSinghs.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.granthiSinghsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const booking: IBooking = { id: 4697 };
      const programDefinition: IProgramDefinition = { id: 21350 };
      booking.programDefinition = programDefinition;
      const location: ILocation = { id: 8454 };
      booking.location = location;
      const assignedGranthi: IGranthiSingh = { id: 5935 };
      booking.assignedGranthi = assignedGranthi;

      activatedRoute.data = of({ booking });
      comp.ngOnInit();

      expect(comp.programDefinitionsSharedCollection()).toContainEqual(programDefinition);
      expect(comp.locationsSharedCollection()).toContainEqual(location);
      expect(comp.granthiSinghsSharedCollection()).toContainEqual(assignedGranthi);
      expect(comp.booking).toEqual(booking);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IBooking>();
      const booking = { id: 1408 };
      vitest.spyOn(bookingFormService, 'getBooking').mockReturnValue(booking);
      vitest.spyOn(bookingService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ booking });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(booking);
      saveSubject.complete();

      // THEN
      expect(bookingFormService.getBooking).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(bookingService.update).toHaveBeenCalledWith(expect.objectContaining(booking));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IBooking>();
      const booking = { id: 1408 };
      vitest.spyOn(bookingFormService, 'getBooking').mockReturnValue({ id: null });
      vitest.spyOn(bookingService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ booking: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(booking);
      saveSubject.complete();

      // THEN
      expect(bookingFormService.getBooking).toHaveBeenCalled();
      expect(bookingService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IBooking>();
      const booking = { id: 1408 };
      vitest.spyOn(bookingService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ booking });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(bookingService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareProgramDefinition', () => {
      it('should forward to programDefinitionService', () => {
        const entity = { id: 21350 };
        const entity2 = { id: 18535 };
        vitest.spyOn(programDefinitionService, 'compareProgramDefinition');
        comp.compareProgramDefinition(entity, entity2);
        expect(programDefinitionService.compareProgramDefinition).toHaveBeenCalledWith(entity, entity2);
      });
    });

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
