import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IAutomationJobLog } from '../automation-job-log.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../automation-job-log.test-samples';

import { AutomationJobLogService, RestAutomationJobLog } from './automation-job-log.service';

const requireRestSample: RestAutomationJobLog = {
  ...sampleWithRequiredData,
  startedAt: sampleWithRequiredData.startedAt?.toJSON(),
  finishedAt: sampleWithRequiredData.finishedAt?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('AutomationJobLog Service', () => {
  let service: AutomationJobLogService;
  let httpMock: HttpTestingController;
  let expectedResult: IAutomationJobLog | IAutomationJobLog[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AutomationJobLogService);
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

    it('should create a AutomationJobLog', () => {
      const automationJobLog = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(automationJobLog).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AutomationJobLog', () => {
      const automationJobLog = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(automationJobLog).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AutomationJobLog', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AutomationJobLog', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AutomationJobLog', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addAutomationJobLogToCollectionIfMissing', () => {
      it('should add a AutomationJobLog to an empty array', () => {
        const automationJobLog: IAutomationJobLog = sampleWithRequiredData;
        expectedResult = service.addAutomationJobLogToCollectionIfMissing([], automationJobLog);
        expect(expectedResult).toEqual([automationJobLog]);
      });

      it('should not add a AutomationJobLog to an array that contains it', () => {
        const automationJobLog: IAutomationJobLog = sampleWithRequiredData;
        const automationJobLogCollection: IAutomationJobLog[] = [
          {
            ...automationJobLog,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAutomationJobLogToCollectionIfMissing(automationJobLogCollection, automationJobLog);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AutomationJobLog to an array that doesn't contain it", () => {
        const automationJobLog: IAutomationJobLog = sampleWithRequiredData;
        const automationJobLogCollection: IAutomationJobLog[] = [sampleWithPartialData];
        expectedResult = service.addAutomationJobLogToCollectionIfMissing(automationJobLogCollection, automationJobLog);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(automationJobLog);
      });

      it('should add only unique AutomationJobLog to an array', () => {
        const automationJobLogArray: IAutomationJobLog[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const automationJobLogCollection: IAutomationJobLog[] = [sampleWithRequiredData];
        expectedResult = service.addAutomationJobLogToCollectionIfMissing(automationJobLogCollection, ...automationJobLogArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const automationJobLog: IAutomationJobLog = sampleWithRequiredData;
        const automationJobLog2: IAutomationJobLog = sampleWithPartialData;
        expectedResult = service.addAutomationJobLogToCollectionIfMissing([], automationJobLog, automationJobLog2);
        expect(expectedResult).toEqual([automationJobLog, automationJobLog2]);
      });

      it('should accept null and undefined values', () => {
        const automationJobLog: IAutomationJobLog = sampleWithRequiredData;
        expectedResult = service.addAutomationJobLogToCollectionIfMissing([], null, automationJobLog, undefined);
        expect(expectedResult).toEqual([automationJobLog]);
      });

      it('should return initial array if no AutomationJobLog is added', () => {
        const automationJobLogCollection: IAutomationJobLog[] = [sampleWithRequiredData];
        expectedResult = service.addAutomationJobLogToCollectionIfMissing(automationJobLogCollection, undefined, null);
        expect(expectedResult).toEqual(automationJobLogCollection);
      });
    });

    describe('compareAutomationJobLog', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAutomationJobLog(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 20300 };
        const entity2 = null;

        const compareResult1 = service.compareAutomationJobLog(entity1, entity2);
        const compareResult2 = service.compareAutomationJobLog(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 20300 };
        const entity2 = { id: 686 };

        const compareResult1 = service.compareAutomationJobLog(entity1, entity2);
        const compareResult2 = service.compareAutomationJobLog(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 20300 };
        const entity2 = { id: 20300 };

        const compareResult1 = service.compareAutomationJobLog(entity1, entity2);
        const compareResult2 = service.compareAutomationJobLog(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
