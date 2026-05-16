import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../program-list-report.test-samples';

import { ProgramListReportFormService } from './program-list-report-form.service';

describe('ProgramListReport Form Service', () => {
  let service: ProgramListReportFormService;

  beforeEach(() => {
    service = TestBed.inject(ProgramListReportFormService);
  });

  describe('Service methods', () => {
    describe('createProgramListReportFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createProgramListReportFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            reportName: expect.any(Object),
            reportType: expect.any(Object),
            periodStartDate: expect.any(Object),
            periodEndDate: expect.any(Object),
            generatedAt: expect.any(Object),
            generatedBy: expect.any(Object),
            exportFormat: expect.any(Object),
            totalPrograms: expect.any(Object),
            totalAnandKaraj: expect.any(Object),
            totalFuneral: expect.any(Object),
            totalAkhandPath: expect.any(Object),
            totalSehajPath: expect.any(Object),
            includedCategories: expect.any(Object),
            includedLocations: expect.any(Object),
            includedGranthis: expect.any(Object),
            printableText: expect.any(Object),
            reportData: expect.any(Object),
            notes: expect.any(Object),
          }),
        );
      });

      it('passing IProgramListReport should create a new form with FormGroup', () => {
        const formGroup = service.createProgramListReportFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            reportName: expect.any(Object),
            reportType: expect.any(Object),
            periodStartDate: expect.any(Object),
            periodEndDate: expect.any(Object),
            generatedAt: expect.any(Object),
            generatedBy: expect.any(Object),
            exportFormat: expect.any(Object),
            totalPrograms: expect.any(Object),
            totalAnandKaraj: expect.any(Object),
            totalFuneral: expect.any(Object),
            totalAkhandPath: expect.any(Object),
            totalSehajPath: expect.any(Object),
            includedCategories: expect.any(Object),
            includedLocations: expect.any(Object),
            includedGranthis: expect.any(Object),
            printableText: expect.any(Object),
            reportData: expect.any(Object),
            notes: expect.any(Object),
          }),
        );
      });
    });

    describe('getProgramListReport', () => {
      it('should return NewProgramListReport for default ProgramListReport initial value', () => {
        const formGroup = service.createProgramListReportFormGroup(sampleWithNewData);

        const programListReport = service.getProgramListReport(formGroup);

        expect(programListReport).toMatchObject(sampleWithNewData);
      });

      it('should return NewProgramListReport for empty ProgramListReport initial value', () => {
        const formGroup = service.createProgramListReportFormGroup();

        const programListReport = service.getProgramListReport(formGroup);

        expect(programListReport).toMatchObject({});
      });

      it('should return IProgramListReport', () => {
        const formGroup = service.createProgramListReportFormGroup(sampleWithRequiredData);

        const programListReport = service.getProgramListReport(formGroup);

        expect(programListReport).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IProgramListReport should not enable id FormControl', () => {
        const formGroup = service.createProgramListReportFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewProgramListReport should disable id FormControl', () => {
        const formGroup = service.createProgramListReportFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
