import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IGranthiPortalPreference } from '../granthi-portal-preference.model';
import {
  sampleWithFullData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithRequiredData,
} from '../granthi-portal-preference.test-samples';

import { GranthiPortalPreferenceService } from './granthi-portal-preference.service';

const requireRestSample: IGranthiPortalPreference = {
  ...sampleWithRequiredData,
};

describe('GranthiPortalPreference Service', () => {
  let service: GranthiPortalPreferenceService;
  let httpMock: HttpTestingController;
  let expectedResult: IGranthiPortalPreference | IGranthiPortalPreference[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(GranthiPortalPreferenceService);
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

    it('should create a GranthiPortalPreference', () => {
      const granthiPortalPreference = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(granthiPortalPreference).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a GranthiPortalPreference', () => {
      const granthiPortalPreference = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(granthiPortalPreference).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a GranthiPortalPreference', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of GranthiPortalPreference', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a GranthiPortalPreference', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addGranthiPortalPreferenceToCollectionIfMissing', () => {
      it('should add a GranthiPortalPreference to an empty array', () => {
        const granthiPortalPreference: IGranthiPortalPreference = sampleWithRequiredData;
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing([], granthiPortalPreference);
        expect(expectedResult).toEqual([granthiPortalPreference]);
      });

      it('should not add a GranthiPortalPreference to an array that contains it', () => {
        const granthiPortalPreference: IGranthiPortalPreference = sampleWithRequiredData;
        const granthiPortalPreferenceCollection: IGranthiPortalPreference[] = [
          {
            ...granthiPortalPreference,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing(
          granthiPortalPreferenceCollection,
          granthiPortalPreference,
        );
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a GranthiPortalPreference to an array that doesn't contain it", () => {
        const granthiPortalPreference: IGranthiPortalPreference = sampleWithRequiredData;
        const granthiPortalPreferenceCollection: IGranthiPortalPreference[] = [sampleWithPartialData];
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing(
          granthiPortalPreferenceCollection,
          granthiPortalPreference,
        );
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(granthiPortalPreference);
      });

      it('should add only unique GranthiPortalPreference to an array', () => {
        const granthiPortalPreferenceArray: IGranthiPortalPreference[] = [
          sampleWithRequiredData,
          sampleWithPartialData,
          sampleWithFullData,
        ];
        const granthiPortalPreferenceCollection: IGranthiPortalPreference[] = [sampleWithRequiredData];
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing(
          granthiPortalPreferenceCollection,
          ...granthiPortalPreferenceArray,
        );
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const granthiPortalPreference: IGranthiPortalPreference = sampleWithRequiredData;
        const granthiPortalPreference2: IGranthiPortalPreference = sampleWithPartialData;
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing([], granthiPortalPreference, granthiPortalPreference2);
        expect(expectedResult).toEqual([granthiPortalPreference, granthiPortalPreference2]);
      });

      it('should accept null and undefined values', () => {
        const granthiPortalPreference: IGranthiPortalPreference = sampleWithRequiredData;
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing([], null, granthiPortalPreference, undefined);
        expect(expectedResult).toEqual([granthiPortalPreference]);
      });

      it('should return initial array if no GranthiPortalPreference is added', () => {
        const granthiPortalPreferenceCollection: IGranthiPortalPreference[] = [sampleWithRequiredData];
        expectedResult = service.addGranthiPortalPreferenceToCollectionIfMissing(granthiPortalPreferenceCollection, undefined, null);
        expect(expectedResult).toEqual(granthiPortalPreferenceCollection);
      });
    });

    describe('compareGranthiPortalPreference', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareGranthiPortalPreference(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 26417 };
        const entity2 = null;

        const compareResult1 = service.compareGranthiPortalPreference(entity1, entity2);
        const compareResult2 = service.compareGranthiPortalPreference(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 26417 };
        const entity2 = { id: 16177 };

        const compareResult1 = service.compareGranthiPortalPreference(entity1, entity2);
        const compareResult2 = service.compareGranthiPortalPreference(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 26417 };
        const entity2 = { id: 26417 };

        const compareResult1 = service.compareGranthiPortalPreference(entity1, entity2);
        const compareResult2 = service.compareGranthiPortalPreference(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
