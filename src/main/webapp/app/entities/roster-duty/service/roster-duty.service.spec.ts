import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IRosterDuty } from '../roster-duty.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../roster-duty.test-samples';

import { RestRosterDuty, RosterDutyService } from './roster-duty.service';

const requireRestSample: RestRosterDuty = {
  ...sampleWithRequiredData,
  dutyDate: sampleWithRequiredData.dutyDate?.format(DATE_FORMAT),
  startTime: sampleWithRequiredData.startTime?.toJSON(),
  endTime: sampleWithRequiredData.endTime?.toJSON(),
  assignedAt: sampleWithRequiredData.assignedAt?.toJSON(),
  respondedAt: sampleWithRequiredData.respondedAt?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
  lastModifiedDate: sampleWithRequiredData.lastModifiedDate?.toJSON(),
};

describe('RosterDuty Service', () => {
  let service: RosterDutyService;
  let httpMock: HttpTestingController;
  let expectedResult: IRosterDuty | IRosterDuty[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(RosterDutyService);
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

    it('should create a RosterDuty', () => {
      const rosterDuty = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(rosterDuty).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a RosterDuty', () => {
      const rosterDuty = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(rosterDuty).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a RosterDuty', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of RosterDuty', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a RosterDuty', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addRosterDutyToCollectionIfMissing', () => {
      it('should add a RosterDuty to an empty array', () => {
        const rosterDuty: IRosterDuty = sampleWithRequiredData;
        expectedResult = service.addRosterDutyToCollectionIfMissing([], rosterDuty);
        expect(expectedResult).toEqual([rosterDuty]);
      });

      it('should not add a RosterDuty to an array that contains it', () => {
        const rosterDuty: IRosterDuty = sampleWithRequiredData;
        const rosterDutyCollection: IRosterDuty[] = [
          {
            ...rosterDuty,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addRosterDutyToCollectionIfMissing(rosterDutyCollection, rosterDuty);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a RosterDuty to an array that doesn't contain it", () => {
        const rosterDuty: IRosterDuty = sampleWithRequiredData;
        const rosterDutyCollection: IRosterDuty[] = [sampleWithPartialData];
        expectedResult = service.addRosterDutyToCollectionIfMissing(rosterDutyCollection, rosterDuty);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(rosterDuty);
      });

      it('should add only unique RosterDuty to an array', () => {
        const rosterDutyArray: IRosterDuty[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const rosterDutyCollection: IRosterDuty[] = [sampleWithRequiredData];
        expectedResult = service.addRosterDutyToCollectionIfMissing(rosterDutyCollection, ...rosterDutyArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const rosterDuty: IRosterDuty = sampleWithRequiredData;
        const rosterDuty2: IRosterDuty = sampleWithPartialData;
        expectedResult = service.addRosterDutyToCollectionIfMissing([], rosterDuty, rosterDuty2);
        expect(expectedResult).toEqual([rosterDuty, rosterDuty2]);
      });

      it('should accept null and undefined values', () => {
        const rosterDuty: IRosterDuty = sampleWithRequiredData;
        expectedResult = service.addRosterDutyToCollectionIfMissing([], null, rosterDuty, undefined);
        expect(expectedResult).toEqual([rosterDuty]);
      });

      it('should return initial array if no RosterDuty is added', () => {
        const rosterDutyCollection: IRosterDuty[] = [sampleWithRequiredData];
        expectedResult = service.addRosterDutyToCollectionIfMissing(rosterDutyCollection, undefined, null);
        expect(expectedResult).toEqual(rosterDutyCollection);
      });
    });

    describe('compareRosterDuty', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareRosterDuty(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 24420 };
        const entity2 = null;

        const compareResult1 = service.compareRosterDuty(entity1, entity2);
        const compareResult2 = service.compareRosterDuty(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 24420 };
        const entity2 = { id: 28477 };

        const compareResult1 = service.compareRosterDuty(entity1, entity2);
        const compareResult2 = service.compareRosterDuty(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 24420 };
        const entity2 = { id: 24420 };

        const compareResult1 = service.compareRosterDuty(entity1, entity2);
        const compareResult2 = service.compareRosterDuty(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
