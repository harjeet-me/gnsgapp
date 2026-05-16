import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IVolunteerDuty } from '../volunteer-duty.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../volunteer-duty.test-samples';

import { RestVolunteerDuty, VolunteerDutyService } from './volunteer-duty.service';

const requireRestSample: RestVolunteerDuty = {
  ...sampleWithRequiredData,
  dutyDate: sampleWithRequiredData.dutyDate?.format(DATE_FORMAT),
  startTime: sampleWithRequiredData.startTime?.toJSON(),
  endTime: sampleWithRequiredData.endTime?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('VolunteerDuty Service', () => {
  let service: VolunteerDutyService;
  let httpMock: HttpTestingController;
  let expectedResult: IVolunteerDuty | IVolunteerDuty[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(VolunteerDutyService);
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

    it('should create a VolunteerDuty', () => {
      const volunteerDuty = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(volunteerDuty).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a VolunteerDuty', () => {
      const volunteerDuty = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(volunteerDuty).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a VolunteerDuty', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of VolunteerDuty', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a VolunteerDuty', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addVolunteerDutyToCollectionIfMissing', () => {
      it('should add a VolunteerDuty to an empty array', () => {
        const volunteerDuty: IVolunteerDuty = sampleWithRequiredData;
        expectedResult = service.addVolunteerDutyToCollectionIfMissing([], volunteerDuty);
        expect(expectedResult).toEqual([volunteerDuty]);
      });

      it('should not add a VolunteerDuty to an array that contains it', () => {
        const volunteerDuty: IVolunteerDuty = sampleWithRequiredData;
        const volunteerDutyCollection: IVolunteerDuty[] = [
          {
            ...volunteerDuty,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addVolunteerDutyToCollectionIfMissing(volunteerDutyCollection, volunteerDuty);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a VolunteerDuty to an array that doesn't contain it", () => {
        const volunteerDuty: IVolunteerDuty = sampleWithRequiredData;
        const volunteerDutyCollection: IVolunteerDuty[] = [sampleWithPartialData];
        expectedResult = service.addVolunteerDutyToCollectionIfMissing(volunteerDutyCollection, volunteerDuty);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(volunteerDuty);
      });

      it('should add only unique VolunteerDuty to an array', () => {
        const volunteerDutyArray: IVolunteerDuty[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const volunteerDutyCollection: IVolunteerDuty[] = [sampleWithRequiredData];
        expectedResult = service.addVolunteerDutyToCollectionIfMissing(volunteerDutyCollection, ...volunteerDutyArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const volunteerDuty: IVolunteerDuty = sampleWithRequiredData;
        const volunteerDuty2: IVolunteerDuty = sampleWithPartialData;
        expectedResult = service.addVolunteerDutyToCollectionIfMissing([], volunteerDuty, volunteerDuty2);
        expect(expectedResult).toEqual([volunteerDuty, volunteerDuty2]);
      });

      it('should accept null and undefined values', () => {
        const volunteerDuty: IVolunteerDuty = sampleWithRequiredData;
        expectedResult = service.addVolunteerDutyToCollectionIfMissing([], null, volunteerDuty, undefined);
        expect(expectedResult).toEqual([volunteerDuty]);
      });

      it('should return initial array if no VolunteerDuty is added', () => {
        const volunteerDutyCollection: IVolunteerDuty[] = [sampleWithRequiredData];
        expectedResult = service.addVolunteerDutyToCollectionIfMissing(volunteerDutyCollection, undefined, null);
        expect(expectedResult).toEqual(volunteerDutyCollection);
      });
    });

    describe('compareVolunteerDuty', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareVolunteerDuty(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 17268 };
        const entity2 = null;

        const compareResult1 = service.compareVolunteerDuty(entity1, entity2);
        const compareResult2 = service.compareVolunteerDuty(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 17268 };
        const entity2 = { id: 4681 };

        const compareResult1 = service.compareVolunteerDuty(entity1, entity2);
        const compareResult2 = service.compareVolunteerDuty(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 17268 };
        const entity2 = { id: 17268 };

        const compareResult1 = service.compareVolunteerDuty(entity1, entity2);
        const compareResult2 = service.compareVolunteerDuty(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
