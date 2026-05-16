import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IMediaArchive } from '../media-archive.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../media-archive.test-samples';

import { MediaArchiveService, RestMediaArchive } from './media-archive.service';

const requireRestSample: RestMediaArchive = {
  ...sampleWithRequiredData,
  mediaDate: sampleWithRequiredData.mediaDate?.format(DATE_FORMAT),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('MediaArchive Service', () => {
  let service: MediaArchiveService;
  let httpMock: HttpTestingController;
  let expectedResult: IMediaArchive | IMediaArchive[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(MediaArchiveService);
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

    it('should create a MediaArchive', () => {
      const mediaArchive = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(mediaArchive).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a MediaArchive', () => {
      const mediaArchive = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(mediaArchive).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a MediaArchive', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of MediaArchive', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a MediaArchive', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addMediaArchiveToCollectionIfMissing', () => {
      it('should add a MediaArchive to an empty array', () => {
        const mediaArchive: IMediaArchive = sampleWithRequiredData;
        expectedResult = service.addMediaArchiveToCollectionIfMissing([], mediaArchive);
        expect(expectedResult).toEqual([mediaArchive]);
      });

      it('should not add a MediaArchive to an array that contains it', () => {
        const mediaArchive: IMediaArchive = sampleWithRequiredData;
        const mediaArchiveCollection: IMediaArchive[] = [
          {
            ...mediaArchive,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addMediaArchiveToCollectionIfMissing(mediaArchiveCollection, mediaArchive);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a MediaArchive to an array that doesn't contain it", () => {
        const mediaArchive: IMediaArchive = sampleWithRequiredData;
        const mediaArchiveCollection: IMediaArchive[] = [sampleWithPartialData];
        expectedResult = service.addMediaArchiveToCollectionIfMissing(mediaArchiveCollection, mediaArchive);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(mediaArchive);
      });

      it('should add only unique MediaArchive to an array', () => {
        const mediaArchiveArray: IMediaArchive[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const mediaArchiveCollection: IMediaArchive[] = [sampleWithRequiredData];
        expectedResult = service.addMediaArchiveToCollectionIfMissing(mediaArchiveCollection, ...mediaArchiveArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const mediaArchive: IMediaArchive = sampleWithRequiredData;
        const mediaArchive2: IMediaArchive = sampleWithPartialData;
        expectedResult = service.addMediaArchiveToCollectionIfMissing([], mediaArchive, mediaArchive2);
        expect(expectedResult).toEqual([mediaArchive, mediaArchive2]);
      });

      it('should accept null and undefined values', () => {
        const mediaArchive: IMediaArchive = sampleWithRequiredData;
        expectedResult = service.addMediaArchiveToCollectionIfMissing([], null, mediaArchive, undefined);
        expect(expectedResult).toEqual([mediaArchive]);
      });

      it('should return initial array if no MediaArchive is added', () => {
        const mediaArchiveCollection: IMediaArchive[] = [sampleWithRequiredData];
        expectedResult = service.addMediaArchiveToCollectionIfMissing(mediaArchiveCollection, undefined, null);
        expect(expectedResult).toEqual(mediaArchiveCollection);
      });
    });

    describe('compareMediaArchive', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareMediaArchive(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 4407 };
        const entity2 = null;

        const compareResult1 = service.compareMediaArchive(entity1, entity2);
        const compareResult2 = service.compareMediaArchive(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 4407 };
        const entity2 = { id: 29299 };

        const compareResult1 = service.compareMediaArchive(entity1, entity2);
        const compareResult2 = service.compareMediaArchive(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 4407 };
        const entity2 = { id: 4407 };

        const compareResult1 = service.compareMediaArchive(entity1, entity2);
        const compareResult2 = service.compareMediaArchive(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
