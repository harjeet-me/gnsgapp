import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IGranthiSingh } from '../granthi-singh.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../granthi-singh.test-samples';

import { GranthiSinghService, RestGranthiSingh } from './granthi-singh.service';

const requireRestSample: RestGranthiSingh = {
  ...sampleWithRequiredData,
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
  lastModifiedDate: sampleWithRequiredData.lastModifiedDate?.toJSON(),
};

describe('GranthiSingh Service', () => {
  let service: GranthiSinghService;
  let httpMock: HttpTestingController;
  let expectedResult: IGranthiSingh | IGranthiSingh[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(GranthiSinghService);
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

    it('should create a GranthiSingh', () => {
      const granthiSingh = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(granthiSingh).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a GranthiSingh', () => {
      const granthiSingh = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(granthiSingh).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a GranthiSingh', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of GranthiSingh', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a GranthiSingh', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addGranthiSinghToCollectionIfMissing', () => {
      it('should add a GranthiSingh to an empty array', () => {
        const granthiSingh: IGranthiSingh = sampleWithRequiredData;
        expectedResult = service.addGranthiSinghToCollectionIfMissing([], granthiSingh);
        expect(expectedResult).toEqual([granthiSingh]);
      });

      it('should not add a GranthiSingh to an array that contains it', () => {
        const granthiSingh: IGranthiSingh = sampleWithRequiredData;
        const granthiSinghCollection: IGranthiSingh[] = [
          {
            ...granthiSingh,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addGranthiSinghToCollectionIfMissing(granthiSinghCollection, granthiSingh);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a GranthiSingh to an array that doesn't contain it", () => {
        const granthiSingh: IGranthiSingh = sampleWithRequiredData;
        const granthiSinghCollection: IGranthiSingh[] = [sampleWithPartialData];
        expectedResult = service.addGranthiSinghToCollectionIfMissing(granthiSinghCollection, granthiSingh);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(granthiSingh);
      });

      it('should add only unique GranthiSingh to an array', () => {
        const granthiSinghArray: IGranthiSingh[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const granthiSinghCollection: IGranthiSingh[] = [sampleWithRequiredData];
        expectedResult = service.addGranthiSinghToCollectionIfMissing(granthiSinghCollection, ...granthiSinghArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const granthiSingh: IGranthiSingh = sampleWithRequiredData;
        const granthiSingh2: IGranthiSingh = sampleWithPartialData;
        expectedResult = service.addGranthiSinghToCollectionIfMissing([], granthiSingh, granthiSingh2);
        expect(expectedResult).toEqual([granthiSingh, granthiSingh2]);
      });

      it('should accept null and undefined values', () => {
        const granthiSingh: IGranthiSingh = sampleWithRequiredData;
        expectedResult = service.addGranthiSinghToCollectionIfMissing([], null, granthiSingh, undefined);
        expect(expectedResult).toEqual([granthiSingh]);
      });

      it('should return initial array if no GranthiSingh is added', () => {
        const granthiSinghCollection: IGranthiSingh[] = [sampleWithRequiredData];
        expectedResult = service.addGranthiSinghToCollectionIfMissing(granthiSinghCollection, undefined, null);
        expect(expectedResult).toEqual(granthiSinghCollection);
      });
    });

    describe('compareGranthiSingh', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareGranthiSingh(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 5935 };
        const entity2 = null;

        const compareResult1 = service.compareGranthiSingh(entity1, entity2);
        const compareResult2 = service.compareGranthiSingh(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 5935 };
        const entity2 = { id: 21886 };

        const compareResult1 = service.compareGranthiSingh(entity1, entity2);
        const compareResult2 = service.compareGranthiSingh(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 5935 };
        const entity2 = { id: 5935 };

        const compareResult1 = service.compareGranthiSingh(entity1, entity2);
        const compareResult2 = service.compareGranthiSingh(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
