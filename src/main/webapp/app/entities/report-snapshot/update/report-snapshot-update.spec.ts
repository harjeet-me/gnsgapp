import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IReportSnapshot } from '../report-snapshot.model';
import { ReportSnapshotService } from '../service/report-snapshot.service';

import { ReportSnapshotFormService } from './report-snapshot-form.service';
import { ReportSnapshotUpdate } from './report-snapshot-update';

describe('ReportSnapshot Management Update Component', () => {
  let comp: ReportSnapshotUpdate;
  let fixture: ComponentFixture<ReportSnapshotUpdate>;
  let activatedRoute: ActivatedRoute;
  let reportSnapshotFormService: ReportSnapshotFormService;
  let reportSnapshotService: ReportSnapshotService;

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

    fixture = TestBed.createComponent(ReportSnapshotUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    reportSnapshotFormService = TestBed.inject(ReportSnapshotFormService);
    reportSnapshotService = TestBed.inject(ReportSnapshotService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const reportSnapshot: IReportSnapshot = { id: 32515 };

      activatedRoute.data = of({ reportSnapshot });
      comp.ngOnInit();

      expect(comp.reportSnapshot).toEqual(reportSnapshot);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IReportSnapshot>();
      const reportSnapshot = { id: 16840 };
      vitest.spyOn(reportSnapshotFormService, 'getReportSnapshot').mockReturnValue(reportSnapshot);
      vitest.spyOn(reportSnapshotService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ reportSnapshot });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(reportSnapshot);
      saveSubject.complete();

      // THEN
      expect(reportSnapshotFormService.getReportSnapshot).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(reportSnapshotService.update).toHaveBeenCalledWith(expect.objectContaining(reportSnapshot));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IReportSnapshot>();
      const reportSnapshot = { id: 16840 };
      vitest.spyOn(reportSnapshotFormService, 'getReportSnapshot').mockReturnValue({ id: null });
      vitest.spyOn(reportSnapshotService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ reportSnapshot: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(reportSnapshot);
      saveSubject.complete();

      // THEN
      expect(reportSnapshotFormService.getReportSnapshot).toHaveBeenCalled();
      expect(reportSnapshotService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IReportSnapshot>();
      const reportSnapshot = { id: 16840 };
      vitest.spyOn(reportSnapshotService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ reportSnapshot });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(reportSnapshotService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
