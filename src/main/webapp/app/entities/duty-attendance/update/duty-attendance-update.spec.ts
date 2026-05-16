import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';
import { RosterDutyService } from 'app/entities/roster-duty/service/roster-duty.service';
import { IDutyAttendance } from '../duty-attendance.model';
import { DutyAttendanceService } from '../service/duty-attendance.service';

import { DutyAttendanceFormService } from './duty-attendance-form.service';
import { DutyAttendanceUpdate } from './duty-attendance-update';

describe('DutyAttendance Management Update Component', () => {
  let comp: DutyAttendanceUpdate;
  let fixture: ComponentFixture<DutyAttendanceUpdate>;
  let activatedRoute: ActivatedRoute;
  let dutyAttendanceFormService: DutyAttendanceFormService;
  let dutyAttendanceService: DutyAttendanceService;
  let rosterDutyService: RosterDutyService;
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

    fixture = TestBed.createComponent(DutyAttendanceUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    dutyAttendanceFormService = TestBed.inject(DutyAttendanceFormService);
    dutyAttendanceService = TestBed.inject(DutyAttendanceService);
    rosterDutyService = TestBed.inject(RosterDutyService);
    granthiSinghService = TestBed.inject(GranthiSinghService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call RosterDuty query and add missing value', () => {
      const dutyAttendance: IDutyAttendance = { id: 57 };
      const rosterDuty: IRosterDuty = { id: 24420 };
      dutyAttendance.rosterDuty = rosterDuty;

      const rosterDutyCollection: IRosterDuty[] = [{ id: 24420 }];
      vitest.spyOn(rosterDutyService, 'query').mockReturnValue(of(new HttpResponse({ body: rosterDutyCollection })));
      const additionalRosterDuties = [rosterDuty];
      const expectedCollection: IRosterDuty[] = [...additionalRosterDuties, ...rosterDutyCollection];
      vitest.spyOn(rosterDutyService, 'addRosterDutyToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ dutyAttendance });
      comp.ngOnInit();

      expect(rosterDutyService.query).toHaveBeenCalled();
      expect(rosterDutyService.addRosterDutyToCollectionIfMissing).toHaveBeenCalledWith(
        rosterDutyCollection,
        ...additionalRosterDuties.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.rosterDutiesSharedCollection()).toEqual(expectedCollection);
    });

    it('should call GranthiSingh query and add missing value', () => {
      const dutyAttendance: IDutyAttendance = { id: 57 };
      const granthi: IGranthiSingh = { id: 5935 };
      dutyAttendance.granthi = granthi;

      const granthiSinghCollection: IGranthiSingh[] = [{ id: 5935 }];
      vitest.spyOn(granthiSinghService, 'query').mockReturnValue(of(new HttpResponse({ body: granthiSinghCollection })));
      const additionalGranthiSinghs = [granthi];
      const expectedCollection: IGranthiSingh[] = [...additionalGranthiSinghs, ...granthiSinghCollection];
      vitest.spyOn(granthiSinghService, 'addGranthiSinghToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ dutyAttendance });
      comp.ngOnInit();

      expect(granthiSinghService.query).toHaveBeenCalled();
      expect(granthiSinghService.addGranthiSinghToCollectionIfMissing).toHaveBeenCalledWith(
        granthiSinghCollection,
        ...additionalGranthiSinghs.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.granthiSinghsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const dutyAttendance: IDutyAttendance = { id: 57 };
      const rosterDuty: IRosterDuty = { id: 24420 };
      dutyAttendance.rosterDuty = rosterDuty;
      const granthi: IGranthiSingh = { id: 5935 };
      dutyAttendance.granthi = granthi;

      activatedRoute.data = of({ dutyAttendance });
      comp.ngOnInit();

      expect(comp.rosterDutiesSharedCollection()).toContainEqual(rosterDuty);
      expect(comp.granthiSinghsSharedCollection()).toContainEqual(granthi);
      expect(comp.dutyAttendance).toEqual(dutyAttendance);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IDutyAttendance>();
      const dutyAttendance = { id: 6809 };
      vitest.spyOn(dutyAttendanceFormService, 'getDutyAttendance').mockReturnValue(dutyAttendance);
      vitest.spyOn(dutyAttendanceService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dutyAttendance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(dutyAttendance);
      saveSubject.complete();

      // THEN
      expect(dutyAttendanceFormService.getDutyAttendance).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(dutyAttendanceService.update).toHaveBeenCalledWith(expect.objectContaining(dutyAttendance));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IDutyAttendance>();
      const dutyAttendance = { id: 6809 };
      vitest.spyOn(dutyAttendanceFormService, 'getDutyAttendance').mockReturnValue({ id: null });
      vitest.spyOn(dutyAttendanceService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dutyAttendance: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(dutyAttendance);
      saveSubject.complete();

      // THEN
      expect(dutyAttendanceFormService.getDutyAttendance).toHaveBeenCalled();
      expect(dutyAttendanceService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IDutyAttendance>();
      const dutyAttendance = { id: 6809 };
      vitest.spyOn(dutyAttendanceService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dutyAttendance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(dutyAttendanceService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareRosterDuty', () => {
      it('should forward to rosterDutyService', () => {
        const entity = { id: 24420 };
        const entity2 = { id: 28477 };
        vitest.spyOn(rosterDutyService, 'compareRosterDuty');
        comp.compareRosterDuty(entity, entity2);
        expect(rosterDutyService.compareRosterDuty).toHaveBeenCalledWith(entity, entity2);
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
