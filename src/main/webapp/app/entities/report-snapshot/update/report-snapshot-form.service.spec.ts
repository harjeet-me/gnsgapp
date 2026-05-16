import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../report-snapshot.test-samples';

import { ReportSnapshotFormService } from './report-snapshot-form.service';

describe('ReportSnapshot Form Service', () => {
  let service: ReportSnapshotFormService;

  beforeEach(() => {
    service = TestBed.inject(ReportSnapshotFormService);
  });

  describe('Service methods', () => {
    describe('createReportSnapshotFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createReportSnapshotFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            reportType: expect.any(Object),
            reportName: expect.any(Object),
            periodStartDate: expect.any(Object),
            periodEndDate: expect.any(Object),
            generatedFor: expect.any(Object),
            exportFormat: expect.any(Object),
            totalBookings: expect.any(Object),
            totalDuties: expect.any(Object),
            totalCompletedDuties: expect.any(Object),
            totalDeclinedDuties: expect.any(Object),
            totalAbsentDuties: expect.any(Object),
            totalPaymentAmount: expect.any(Object),
            generatedAt: expect.any(Object),
            generatedBy: expect.any(Object),
            reportData: expect.any(Object),
            notes: expect.any(Object),
          }),
        );
      });

      it('passing IReportSnapshot should create a new form with FormGroup', () => {
        const formGroup = service.createReportSnapshotFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            reportType: expect.any(Object),
            reportName: expect.any(Object),
            periodStartDate: expect.any(Object),
            periodEndDate: expect.any(Object),
            generatedFor: expect.any(Object),
            exportFormat: expect.any(Object),
            totalBookings: expect.any(Object),
            totalDuties: expect.any(Object),
            totalCompletedDuties: expect.any(Object),
            totalDeclinedDuties: expect.any(Object),
            totalAbsentDuties: expect.any(Object),
            totalPaymentAmount: expect.any(Object),
            generatedAt: expect.any(Object),
            generatedBy: expect.any(Object),
            reportData: expect.any(Object),
            notes: expect.any(Object),
          }),
        );
      });
    });

    describe('getReportSnapshot', () => {
      it('should return NewReportSnapshot for default ReportSnapshot initial value', () => {
        const formGroup = service.createReportSnapshotFormGroup(sampleWithNewData);

        const reportSnapshot = service.getReportSnapshot(formGroup);

        expect(reportSnapshot).toMatchObject(sampleWithNewData);
      });

      it('should return NewReportSnapshot for empty ReportSnapshot initial value', () => {
        const formGroup = service.createReportSnapshotFormGroup();

        const reportSnapshot = service.getReportSnapshot(formGroup);

        expect(reportSnapshot).toMatchObject({});
      });

      it('should return IReportSnapshot', () => {
        const formGroup = service.createReportSnapshotFormGroup(sampleWithRequiredData);

        const reportSnapshot = service.getReportSnapshot(formGroup);

        expect(reportSnapshot).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IReportSnapshot should not enable id FormControl', () => {
        const formGroup = service.createReportSnapshotFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewReportSnapshot should disable id FormControl', () => {
        const formGroup = service.createReportSnapshotFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
