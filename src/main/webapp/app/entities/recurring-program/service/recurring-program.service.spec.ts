import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IRecurringProgram } from '../recurring-program.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../recurring-program.test-samples';

import { RecurringProgramService, RestRecurringProgram } from './recurring-program.service';

const requireRestSample: RestRecurringProgram = {
  ...sampleWithRequiredData,
  startDate: sampleWithRequiredData.startDate?.format(DATE_FORMAT),
  endDate: sampleWithRequiredData.endDate?.format(DATE_FORMAT),
  nextRunDate: sampleWithRequiredData.nextRunDate?.format(DATE_FORMAT),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('RecurringProgram Service', () => {
  let service: RecurringProgramService;
  let httpMock: HttpTestingController;
  let expectedResult: IRecurringProgram | IRecurringProgram[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(RecurringProgramService);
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

    it('should create a RecurringProgram', () => {
      const recurringProgram = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(recurringProgram).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a RecurringProgram', () => {
      const recurringProgram = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(recurringProgram).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a RecurringProgram', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of RecurringProgram', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a RecurringProgram', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addRecurringProgramToCollectionIfMissing', () => {
      it('should add a RecurringProgram to an empty array', () => {
        const recurringProgram: IRecurringProgram = sampleWithRequiredData;
        expectedResult = service.addRecurringProgramToCollectionIfMissing([], recurringProgram);
        expect(expectedResult).toEqual([recurringProgram]);
      });

      it('should not add a RecurringProgram to an array that contains it', () => {
        const recurringProgram: IRecurringProgram = sampleWithRequiredData;
        const recurringProgramCollection: IRecurringProgram[] = [
          {
            ...recurringProgram,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addRecurringProgramToCollectionIfMissing(recurringProgramCollection, recurringProgram);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a RecurringProgram to an array that doesn't contain it", () => {
        const recurringProgram: IRecurringProgram = sampleWithRequiredData;
        const recurringProgramCollection: IRecurringProgram[] = [sampleWithPartialData];
        expectedResult = service.addRecurringProgramToCollectionIfMissing(recurringProgramCollection, recurringProgram);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(recurringProgram);
      });

      it('should add only unique RecurringProgram to an array', () => {
        const recurringProgramArray: IRecurringProgram[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const recurringProgramCollection: IRecurringProgram[] = [sampleWithRequiredData];
        expectedResult = service.addRecurringProgramToCollectionIfMissing(recurringProgramCollection, ...recurringProgramArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const recurringProgram: IRecurringProgram = sampleWithRequiredData;
        const recurringProgram2: IRecurringProgram = sampleWithPartialData;
        expectedResult = service.addRecurringProgramToCollectionIfMissing([], recurringProgram, recurringProgram2);
        expect(expectedResult).toEqual([recurringProgram, recurringProgram2]);
      });

      it('should accept null and undefined values', () => {
        const recurringProgram: IRecurringProgram = sampleWithRequiredData;
        expectedResult = service.addRecurringProgramToCollectionIfMissing([], null, recurringProgram, undefined);
        expect(expectedResult).toEqual([recurringProgram]);
      });

      it('should return initial array if no RecurringProgram is added', () => {
        const recurringProgramCollection: IRecurringProgram[] = [sampleWithRequiredData];
        expectedResult = service.addRecurringProgramToCollectionIfMissing(recurringProgramCollection, undefined, null);
        expect(expectedResult).toEqual(recurringProgramCollection);
      });
    });

    describe('compareRecurringProgram', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareRecurringProgram(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 16034 };
        const entity2 = null;

        const compareResult1 = service.compareRecurringProgram(entity1, entity2);
        const compareResult2 = service.compareRecurringProgram(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 16034 };
        const entity2 = { id: 16231 };

        const compareResult1 = service.compareRecurringProgram(entity1, entity2);
        const compareResult2 = service.compareRecurringProgram(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 16034 };
        const entity2 = { id: 16034 };

        const compareResult1 = service.compareRecurringProgram(entity1, entity2);
        const compareResult2 = service.compareRecurringProgram(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
