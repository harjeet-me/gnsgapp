import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IAnandKarajBooking } from '../anand-karaj-booking.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../anand-karaj-booking.test-samples';

import { AnandKarajBookingService, RestAnandKarajBooking } from './anand-karaj-booking.service';

const requireRestSample: RestAnandKarajBooking = {
  ...sampleWithRequiredData,
  anandKarajDate: sampleWithRequiredData.anandKarajDate?.format(DATE_FORMAT),
  startTime: sampleWithRequiredData.startTime?.toJSON(),
  endTime: sampleWithRequiredData.endTime?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
  lastModifiedDate: sampleWithRequiredData.lastModifiedDate?.toJSON(),
};

describe('AnandKarajBooking Service', () => {
  let service: AnandKarajBookingService;
  let httpMock: HttpTestingController;
  let expectedResult: IAnandKarajBooking | IAnandKarajBooking[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AnandKarajBookingService);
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

    it('should create a AnandKarajBooking', () => {
      const anandKarajBooking = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(anandKarajBooking).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AnandKarajBooking', () => {
      const anandKarajBooking = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(anandKarajBooking).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AnandKarajBooking', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AnandKarajBooking', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AnandKarajBooking', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addAnandKarajBookingToCollectionIfMissing', () => {
      it('should add a AnandKarajBooking to an empty array', () => {
        const anandKarajBooking: IAnandKarajBooking = sampleWithRequiredData;
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing([], anandKarajBooking);
        expect(expectedResult).toEqual([anandKarajBooking]);
      });

      it('should not add a AnandKarajBooking to an array that contains it', () => {
        const anandKarajBooking: IAnandKarajBooking = sampleWithRequiredData;
        const anandKarajBookingCollection: IAnandKarajBooking[] = [
          {
            ...anandKarajBooking,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing(anandKarajBookingCollection, anandKarajBooking);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AnandKarajBooking to an array that doesn't contain it", () => {
        const anandKarajBooking: IAnandKarajBooking = sampleWithRequiredData;
        const anandKarajBookingCollection: IAnandKarajBooking[] = [sampleWithPartialData];
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing(anandKarajBookingCollection, anandKarajBooking);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(anandKarajBooking);
      });

      it('should add only unique AnandKarajBooking to an array', () => {
        const anandKarajBookingArray: IAnandKarajBooking[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const anandKarajBookingCollection: IAnandKarajBooking[] = [sampleWithRequiredData];
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing(anandKarajBookingCollection, ...anandKarajBookingArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const anandKarajBooking: IAnandKarajBooking = sampleWithRequiredData;
        const anandKarajBooking2: IAnandKarajBooking = sampleWithPartialData;
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing([], anandKarajBooking, anandKarajBooking2);
        expect(expectedResult).toEqual([anandKarajBooking, anandKarajBooking2]);
      });

      it('should accept null and undefined values', () => {
        const anandKarajBooking: IAnandKarajBooking = sampleWithRequiredData;
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing([], null, anandKarajBooking, undefined);
        expect(expectedResult).toEqual([anandKarajBooking]);
      });

      it('should return initial array if no AnandKarajBooking is added', () => {
        const anandKarajBookingCollection: IAnandKarajBooking[] = [sampleWithRequiredData];
        expectedResult = service.addAnandKarajBookingToCollectionIfMissing(anandKarajBookingCollection, undefined, null);
        expect(expectedResult).toEqual(anandKarajBookingCollection);
      });
    });

    describe('compareAnandKarajBooking', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAnandKarajBooking(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 23185 };
        const entity2 = null;

        const compareResult1 = service.compareAnandKarajBooking(entity1, entity2);
        const compareResult2 = service.compareAnandKarajBooking(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 23185 };
        const entity2 = { id: 10268 };

        const compareResult1 = service.compareAnandKarajBooking(entity1, entity2);
        const compareResult2 = service.compareAnandKarajBooking(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 23185 };
        const entity2 = { id: 23185 };

        const compareResult1 = service.compareAnandKarajBooking(entity1, entity2);
        const compareResult2 = service.compareAnandKarajBooking(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
