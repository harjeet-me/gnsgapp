import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IProgramListReport } from '../program-list-report.model';
import { ProgramListReportService } from '../service/program-list-report.service';

import { ProgramListReportFormService } from './program-list-report-form.service';
import { ProgramListReportUpdate } from './program-list-report-update';

describe('ProgramListReport Management Update Component', () => {
  let comp: ProgramListReportUpdate;
  let fixture: ComponentFixture<ProgramListReportUpdate>;
  let activatedRoute: ActivatedRoute;
  let programListReportFormService: ProgramListReportFormService;
  let programListReportService: ProgramListReportService;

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

    fixture = TestBed.createComponent(ProgramListReportUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    programListReportFormService = TestBed.inject(ProgramListReportFormService);
    programListReportService = TestBed.inject(ProgramListReportService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const programListReport: IProgramListReport = { id: 11891 };

      activatedRoute.data = of({ programListReport });
      comp.ngOnInit();

      expect(comp.programListReport).toEqual(programListReport);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IProgramListReport>();
      const programListReport = { id: 12148 };
      vitest.spyOn(programListReportFormService, 'getProgramListReport').mockReturnValue(programListReport);
      vitest.spyOn(programListReportService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ programListReport });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(programListReport);
      saveSubject.complete();

      // THEN
      expect(programListReportFormService.getProgramListReport).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(programListReportService.update).toHaveBeenCalledWith(expect.objectContaining(programListReport));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IProgramListReport>();
      const programListReport = { id: 12148 };
      vitest.spyOn(programListReportFormService, 'getProgramListReport').mockReturnValue({ id: null });
      vitest.spyOn(programListReportService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ programListReport: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(programListReport);
      saveSubject.complete();

      // THEN
      expect(programListReportFormService.getProgramListReport).toHaveBeenCalled();
      expect(programListReportService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IProgramListReport>();
      const programListReport = { id: 12148 };
      vitest.spyOn(programListReportService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ programListReport });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(programListReportService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
