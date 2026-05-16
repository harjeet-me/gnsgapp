import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IMessageLog } from '../message-log.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../message-log.test-samples';

import { MessageLogService, RestMessageLog } from './message-log.service';

const requireRestSample: RestMessageLog = {
  ...sampleWithRequiredData,
  sentAt: sampleWithRequiredData.sentAt?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('MessageLog Service', () => {
  let service: MessageLogService;
  let httpMock: HttpTestingController;
  let expectedResult: IMessageLog | IMessageLog[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(MessageLogService);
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

    it('should create a MessageLog', () => {
      const messageLog = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(messageLog).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a MessageLog', () => {
      const messageLog = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(messageLog).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a MessageLog', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of MessageLog', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a MessageLog', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addMessageLogToCollectionIfMissing', () => {
      it('should add a MessageLog to an empty array', () => {
        const messageLog: IMessageLog = sampleWithRequiredData;
        expectedResult = service.addMessageLogToCollectionIfMissing([], messageLog);
        expect(expectedResult).toEqual([messageLog]);
      });

      it('should not add a MessageLog to an array that contains it', () => {
        const messageLog: IMessageLog = sampleWithRequiredData;
        const messageLogCollection: IMessageLog[] = [
          {
            ...messageLog,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addMessageLogToCollectionIfMissing(messageLogCollection, messageLog);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a MessageLog to an array that doesn't contain it", () => {
        const messageLog: IMessageLog = sampleWithRequiredData;
        const messageLogCollection: IMessageLog[] = [sampleWithPartialData];
        expectedResult = service.addMessageLogToCollectionIfMissing(messageLogCollection, messageLog);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(messageLog);
      });

      it('should add only unique MessageLog to an array', () => {
        const messageLogArray: IMessageLog[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const messageLogCollection: IMessageLog[] = [sampleWithRequiredData];
        expectedResult = service.addMessageLogToCollectionIfMissing(messageLogCollection, ...messageLogArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const messageLog: IMessageLog = sampleWithRequiredData;
        const messageLog2: IMessageLog = sampleWithPartialData;
        expectedResult = service.addMessageLogToCollectionIfMissing([], messageLog, messageLog2);
        expect(expectedResult).toEqual([messageLog, messageLog2]);
      });

      it('should accept null and undefined values', () => {
        const messageLog: IMessageLog = sampleWithRequiredData;
        expectedResult = service.addMessageLogToCollectionIfMissing([], null, messageLog, undefined);
        expect(expectedResult).toEqual([messageLog]);
      });

      it('should return initial array if no MessageLog is added', () => {
        const messageLogCollection: IMessageLog[] = [sampleWithRequiredData];
        expectedResult = service.addMessageLogToCollectionIfMissing(messageLogCollection, undefined, null);
        expect(expectedResult).toEqual(messageLogCollection);
      });
    });

    describe('compareMessageLog', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareMessageLog(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 22961 };
        const entity2 = null;

        const compareResult1 = service.compareMessageLog(entity1, entity2);
        const compareResult2 = service.compareMessageLog(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 22961 };
        const entity2 = { id: 4793 };

        const compareResult1 = service.compareMessageLog(entity1, entity2);
        const compareResult2 = service.compareMessageLog(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 22961 };
        const entity2 = { id: 22961 };

        const compareResult1 = service.compareMessageLog(entity1, entity2);
        const compareResult2 = service.compareMessageLog(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
