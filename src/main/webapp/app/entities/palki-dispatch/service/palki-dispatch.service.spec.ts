import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IPalkiDispatch } from '../palki-dispatch.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../palki-dispatch.test-samples';

import { PalkiDispatchService, RestPalkiDispatch } from './palki-dispatch.service';

const requireRestSample: RestPalkiDispatch = {
  ...sampleWithRequiredData,
  dispatchDate: sampleWithRequiredData.dispatchDate?.format(DATE_FORMAT),
  pickupTime: sampleWithRequiredData.pickupTime?.toJSON(),
  returnTime: sampleWithRequiredData.returnTime?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('PalkiDispatch Service', () => {
  let service: PalkiDispatchService;
  let httpMock: HttpTestingController;
  let expectedResult: IPalkiDispatch | IPalkiDispatch[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PalkiDispatchService);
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

    it('should create a PalkiDispatch', () => {
      const palkiDispatch = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(palkiDispatch).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a PalkiDispatch', () => {
      const palkiDispatch = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(palkiDispatch).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a PalkiDispatch', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PalkiDispatch', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PalkiDispatch', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addPalkiDispatchToCollectionIfMissing', () => {
      it('should add a PalkiDispatch to an empty array', () => {
        const palkiDispatch: IPalkiDispatch = sampleWithRequiredData;
        expectedResult = service.addPalkiDispatchToCollectionIfMissing([], palkiDispatch);
        expect(expectedResult).toEqual([palkiDispatch]);
      });

      it('should not add a PalkiDispatch to an array that contains it', () => {
        const palkiDispatch: IPalkiDispatch = sampleWithRequiredData;
        const palkiDispatchCollection: IPalkiDispatch[] = [
          {
            ...palkiDispatch,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPalkiDispatchToCollectionIfMissing(palkiDispatchCollection, palkiDispatch);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PalkiDispatch to an array that doesn't contain it", () => {
        const palkiDispatch: IPalkiDispatch = sampleWithRequiredData;
        const palkiDispatchCollection: IPalkiDispatch[] = [sampleWithPartialData];
        expectedResult = service.addPalkiDispatchToCollectionIfMissing(palkiDispatchCollection, palkiDispatch);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(palkiDispatch);
      });

      it('should add only unique PalkiDispatch to an array', () => {
        const palkiDispatchArray: IPalkiDispatch[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const palkiDispatchCollection: IPalkiDispatch[] = [sampleWithRequiredData];
        expectedResult = service.addPalkiDispatchToCollectionIfMissing(palkiDispatchCollection, ...palkiDispatchArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const palkiDispatch: IPalkiDispatch = sampleWithRequiredData;
        const palkiDispatch2: IPalkiDispatch = sampleWithPartialData;
        expectedResult = service.addPalkiDispatchToCollectionIfMissing([], palkiDispatch, palkiDispatch2);
        expect(expectedResult).toEqual([palkiDispatch, palkiDispatch2]);
      });

      it('should accept null and undefined values', () => {
        const palkiDispatch: IPalkiDispatch = sampleWithRequiredData;
        expectedResult = service.addPalkiDispatchToCollectionIfMissing([], null, palkiDispatch, undefined);
        expect(expectedResult).toEqual([palkiDispatch]);
      });

      it('should return initial array if no PalkiDispatch is added', () => {
        const palkiDispatchCollection: IPalkiDispatch[] = [sampleWithRequiredData];
        expectedResult = service.addPalkiDispatchToCollectionIfMissing(palkiDispatchCollection, undefined, null);
        expect(expectedResult).toEqual(palkiDispatchCollection);
      });
    });

    describe('comparePalkiDispatch', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePalkiDispatch(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 10651 };
        const entity2 = null;

        const compareResult1 = service.comparePalkiDispatch(entity1, entity2);
        const compareResult2 = service.comparePalkiDispatch(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 10651 };
        const entity2 = { id: 16062 };

        const compareResult1 = service.comparePalkiDispatch(entity1, entity2);
        const compareResult2 = service.comparePalkiDispatch(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 10651 };
        const entity2 = { id: 10651 };

        const compareResult1 = service.comparePalkiDispatch(entity1, entity2);
        const compareResult2 = service.comparePalkiDispatch(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
