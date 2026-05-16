import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IProgramListReport } from '../program-list-report.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../program-list-report.test-samples';

import { ProgramListReportService, RestProgramListReport } from './program-list-report.service';

const requireRestSample: RestProgramListReport = {
  ...sampleWithRequiredData,
  periodStartDate: sampleWithRequiredData.periodStartDate?.format(DATE_FORMAT),
  periodEndDate: sampleWithRequiredData.periodEndDate?.format(DATE_FORMAT),
  generatedAt: sampleWithRequiredData.generatedAt?.toJSON(),
};

describe('ProgramListReport Service', () => {
  let service: ProgramListReportService;
  let httpMock: HttpTestingController;
  let expectedResult: IProgramListReport | IProgramListReport[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ProgramListReportService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a ProgramListReport', () => {
      const programListReport = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(programListReport).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ProgramListReport', () => {
      const programListReport = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(programListReport).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ProgramListReport', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ProgramListReport', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ProgramListReport', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addProgramListReportToCollectionIfMissing', () => {
      it('should add a ProgramListReport to an empty array', () => {
        const programListReport: IProgramListReport = sampleWithRequiredData;
        expectedResult = service.addProgramListReportToCollectionIfMissing([], programListReport);
        expect(expectedResult).toEqual([programListReport]);
      });

      it('should not add a ProgramListReport to an array that contains it', () => {
        const programListReport: IProgramListReport = sampleWithRequiredData;
        const programListReportCollection: IProgramListReport[] = [
          {
            ...programListReport,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addProgramListReportToCollectionIfMissing(programListReportCollection, programListReport);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ProgramListReport to an array that doesn't contain it", () => {
        const programListReport: IProgramListReport = sampleWithRequiredData;
        const programListReportCollection: IProgramListReport[] = [sampleWithPartialData];
        expectedResult = service.addProgramListReportToCollectionIfMissing(programListReportCollection, programListReport);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(programListReport);
      });

      it('should add only unique ProgramListReport to an array', () => {
        const programListReportArray: IProgramListReport[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const programListReportCollection: IProgramListReport[] = [sampleWithRequiredData];
        expectedResult = service.addProgramListReportToCollectionIfMissing(programListReportCollection, ...programListReportArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const programListReport: IProgramListReport = sampleWithRequiredData;
        const programListReport2: IProgramListReport = sampleWithPartialData;
        expectedResult = service.addProgramListReportToCollectionIfMissing([], programListReport, programListReport2);
        expect(expectedResult).toEqual([programListReport, programListReport2]);
      });

      it('should accept null and undefined values', () => {
        const programListReport: IProgramListReport = sampleWithRequiredData;
        expectedResult = service.addProgramListReportToCollectionIfMissing([], null, programListReport, undefined);
        expect(expectedResult).toEqual([programListReport]);
      });

      it('should return initial array if no ProgramListReport is added', () => {
        const programListReportCollection: IProgramListReport[] = [sampleWithRequiredData];
        expectedResult = service.addProgramListReportToCollectionIfMissing(programListReportCollection, undefined, null);
        expect(expectedResult).toEqual(programListReportCollection);
      });
    });

    describe('compareProgramListReport', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareProgramListReport(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 12148 };
        const entity2 = null;

        const compareResult1 = service.compareProgramListReport(entity1, entity2);
        const compareResult2 = service.compareProgramListReport(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 12148 };
        const entity2 = { id: 11891 };

        const compareResult1 = service.compareProgramListReport(entity1, entity2);
        const compareResult2 = service.compareProgramListReport(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 12148 };
        const entity2 = { id: 12148 };

        const compareResult1 = service.compareProgramListReport(entity1, entity2);
        const compareResult2 = service.compareProgramListReport(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
