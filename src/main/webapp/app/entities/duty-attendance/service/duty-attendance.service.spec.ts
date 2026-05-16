import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IDutyAttendance } from '../duty-attendance.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../duty-attendance.test-samples';

import { DutyAttendanceService, RestDutyAttendance } from './duty-attendance.service';

const requireRestSample: RestDutyAttendance = {
  ...sampleWithRequiredData,
  attendanceDate: sampleWithRequiredData.attendanceDate?.format(DATE_FORMAT),
  checkInTime: sampleWithRequiredData.checkInTime?.toJSON(),
  checkOutTime: sampleWithRequiredData.checkOutTime?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('DutyAttendance Service', () => {
  let service: DutyAttendanceService;
  let httpMock: HttpTestingController;
  let expectedResult: IDutyAttendance | IDutyAttendance[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DutyAttendanceService);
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

    it('should create a DutyAttendance', () => {
      const dutyAttendance = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(dutyAttendance).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a DutyAttendance', () => {
      const dutyAttendance = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(dutyAttendance).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a DutyAttendance', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of DutyAttendance', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a DutyAttendance', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addDutyAttendanceToCollectionIfMissing', () => {
      it('should add a DutyAttendance to an empty array', () => {
        const dutyAttendance: IDutyAttendance = sampleWithRequiredData;
        expectedResult = service.addDutyAttendanceToCollectionIfMissing([], dutyAttendance);
        expect(expectedResult).toEqual([dutyAttendance]);
      });

      it('should not add a DutyAttendance to an array that contains it', () => {
        const dutyAttendance: IDutyAttendance = sampleWithRequiredData;
        const dutyAttendanceCollection: IDutyAttendance[] = [
          {
            ...dutyAttendance,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDutyAttendanceToCollectionIfMissing(dutyAttendanceCollection, dutyAttendance);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a DutyAttendance to an array that doesn't contain it", () => {
        const dutyAttendance: IDutyAttendance = sampleWithRequiredData;
        const dutyAttendanceCollection: IDutyAttendance[] = [sampleWithPartialData];
        expectedResult = service.addDutyAttendanceToCollectionIfMissing(dutyAttendanceCollection, dutyAttendance);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(dutyAttendance);
      });

      it('should add only unique DutyAttendance to an array', () => {
        const dutyAttendanceArray: IDutyAttendance[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const dutyAttendanceCollection: IDutyAttendance[] = [sampleWithRequiredData];
        expectedResult = service.addDutyAttendanceToCollectionIfMissing(dutyAttendanceCollection, ...dutyAttendanceArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const dutyAttendance: IDutyAttendance = sampleWithRequiredData;
        const dutyAttendance2: IDutyAttendance = sampleWithPartialData;
        expectedResult = service.addDutyAttendanceToCollectionIfMissing([], dutyAttendance, dutyAttendance2);
        expect(expectedResult).toEqual([dutyAttendance, dutyAttendance2]);
      });

      it('should accept null and undefined values', () => {
        const dutyAttendance: IDutyAttendance = sampleWithRequiredData;
        expectedResult = service.addDutyAttendanceToCollectionIfMissing([], null, dutyAttendance, undefined);
        expect(expectedResult).toEqual([dutyAttendance]);
      });

      it('should return initial array if no DutyAttendance is added', () => {
        const dutyAttendanceCollection: IDutyAttendance[] = [sampleWithRequiredData];
        expectedResult = service.addDutyAttendanceToCollectionIfMissing(dutyAttendanceCollection, undefined, null);
        expect(expectedResult).toEqual(dutyAttendanceCollection);
      });
    });

    describe('compareDutyAttendance', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDutyAttendance(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 6809 };
        const entity2 = null;

        const compareResult1 = service.compareDutyAttendance(entity1, entity2);
        const compareResult2 = service.compareDutyAttendance(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 6809 };
        const entity2 = { id: 57 };

        const compareResult1 = service.compareDutyAttendance(entity1, entity2);
        const compareResult2 = service.compareDutyAttendance(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 6809 };
        const entity2 = { id: 6809 };

        const compareResult1 = service.compareDutyAttendance(entity1, entity2);
        const compareResult2 = service.compareDutyAttendance(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
