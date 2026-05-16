import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ILocation } from 'app/entities/location/location.model';
import { LocationService } from 'app/entities/location/service/location.service';
import { IProgramDefinition } from 'app/entities/program-definition/program-definition.model';
import { ProgramDefinitionService } from 'app/entities/program-definition/service/program-definition.service';
import { IRecurringProgram } from '../recurring-program.model';
import { RecurringProgramService } from '../service/recurring-program.service';

import { RecurringProgramFormService } from './recurring-program-form.service';
import { RecurringProgramUpdate } from './recurring-program-update';

describe('RecurringProgram Management Update Component', () => {
  let comp: RecurringProgramUpdate;
  let fixture: ComponentFixture<RecurringProgramUpdate>;
  let activatedRoute: ActivatedRoute;
  let recurringProgramFormService: RecurringProgramFormService;
  let recurringProgramService: RecurringProgramService;
  let programDefinitionService: ProgramDefinitionService;
  let locationService: LocationService;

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

    fixture = TestBed.createComponent(RecurringProgramUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    recurringProgramFormService = TestBed.inject(RecurringProgramFormService);
    recurringProgramService = TestBed.inject(RecurringProgramService);
    programDefinitionService = TestBed.inject(ProgramDefinitionService);
    locationService = TestBed.inject(LocationService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call ProgramDefinition query and add missing value', () => {
      const recurringProgram: IRecurringProgram = { id: 16231 };
      const programDefinition: IProgramDefinition = { id: 21350 };
      recurringProgram.programDefinition = programDefinition;

      const programDefinitionCollection: IProgramDefinition[] = [{ id: 21350 }];
      vitest.spyOn(programDefinitionService, 'query').mockReturnValue(of(new HttpResponse({ body: programDefinitionCollection })));
      const additionalProgramDefinitions = [programDefinition];
      const expectedCollection: IProgramDefinition[] = [...additionalProgramDefinitions, ...programDefinitionCollection];
      vitest.spyOn(programDefinitionService, 'addProgramDefinitionToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ recurringProgram });
      comp.ngOnInit();

      expect(programDefinitionService.query).toHaveBeenCalled();
      expect(programDefinitionService.addProgramDefinitionToCollectionIfMissing).toHaveBeenCalledWith(
        programDefinitionCollection,
        ...additionalProgramDefinitions.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.programDefinitionsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Location query and add missing value', () => {
      const recurringProgram: IRecurringProgram = { id: 16231 };
      const location: ILocation = { id: 8454 };
      recurringProgram.location = location;

      const locationCollection: ILocation[] = [{ id: 8454 }];
      vitest.spyOn(locationService, 'query').mockReturnValue(of(new HttpResponse({ body: locationCollection })));
      const additionalLocations = [location];
      const expectedCollection: ILocation[] = [...additionalLocations, ...locationCollection];
      vitest.spyOn(locationService, 'addLocationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ recurringProgram });
      comp.ngOnInit();

      expect(locationService.query).toHaveBeenCalled();
      expect(locationService.addLocationToCollectionIfMissing).toHaveBeenCalledWith(
        locationCollection,
        ...additionalLocations.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.locationsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const recurringProgram: IRecurringProgram = { id: 16231 };
      const programDefinition: IProgramDefinition = { id: 21350 };
      recurringProgram.programDefinition = programDefinition;
      const location: ILocation = { id: 8454 };
      recurringProgram.location = location;

      activatedRoute.data = of({ recurringProgram });
      comp.ngOnInit();

      expect(comp.programDefinitionsSharedCollection()).toContainEqual(programDefinition);
      expect(comp.locationsSharedCollection()).toContainEqual(location);
      expect(comp.recurringProgram).toEqual(recurringProgram);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IRecurringProgram>();
      const recurringProgram = { id: 16034 };
      vitest.spyOn(recurringProgramFormService, 'getRecurringProgram').mockReturnValue(recurringProgram);
      vitest.spyOn(recurringProgramService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recurringProgram });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(recurringProgram);
      saveSubject.complete();

      // THEN
      expect(recurringProgramFormService.getRecurringProgram).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(recurringProgramService.update).toHaveBeenCalledWith(expect.objectContaining(recurringProgram));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IRecurringProgram>();
      const recurringProgram = { id: 16034 };
      vitest.spyOn(recurringProgramFormService, 'getRecurringProgram').mockReturnValue({ id: null });
      vitest.spyOn(recurringProgramService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recurringProgram: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(recurringProgram);
      saveSubject.complete();

      // THEN
      expect(recurringProgramFormService.getRecurringProgram).toHaveBeenCalled();
      expect(recurringProgramService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IRecurringProgram>();
      const recurringProgram = { id: 16034 };
      vitest.spyOn(recurringProgramService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recurringProgram });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(recurringProgramService.update).toHaveBeenCalled();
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
  });
});
