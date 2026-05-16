import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IAuditEvent } from '../audit-event.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../audit-event.test-samples';

import { AuditEventService, RestAuditEvent } from './audit-event.service';

const requireRestSample: RestAuditEvent = {
  ...sampleWithRequiredData,
  changedAt: sampleWithRequiredData.changedAt?.toJSON(),
};

describe('AuditEvent Service', () => {
  let service: AuditEventService;
  let httpMock: HttpTestingController;
  let expectedResult: IAuditEvent | IAuditEvent[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AuditEventService);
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

    it('should create a AuditEvent', () => {
      const auditEvent = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(auditEvent).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AuditEvent', () => {
      const auditEvent = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(auditEvent).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AuditEvent', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AuditEvent', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AuditEvent', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addAuditEventToCollectionIfMissing', () => {
      it('should add a AuditEvent to an empty array', () => {
        const auditEvent: IAuditEvent = sampleWithRequiredData;
        expectedResult = service.addAuditEventToCollectionIfMissing([], auditEvent);
        expect(expectedResult).toEqual([auditEvent]);
      });

      it('should not add a AuditEvent to an array that contains it', () => {
        const auditEvent: IAuditEvent = sampleWithRequiredData;
        const auditEventCollection: IAuditEvent[] = [
          {
            ...auditEvent,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAuditEventToCollectionIfMissing(auditEventCollection, auditEvent);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AuditEvent to an array that doesn't contain it", () => {
        const auditEvent: IAuditEvent = sampleWithRequiredData;
        const auditEventCollection: IAuditEvent[] = [sampleWithPartialData];
        expectedResult = service.addAuditEventToCollectionIfMissing(auditEventCollection, auditEvent);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(auditEvent);
      });

      it('should add only unique AuditEvent to an array', () => {
        const auditEventArray: IAuditEvent[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const auditEventCollection: IAuditEvent[] = [sampleWithRequiredData];
        expectedResult = service.addAuditEventToCollectionIfMissing(auditEventCollection, ...auditEventArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const auditEvent: IAuditEvent = sampleWithRequiredData;
        const auditEvent2: IAuditEvent = sampleWithPartialData;
        expectedResult = service.addAuditEventToCollectionIfMissing([], auditEvent, auditEvent2);
        expect(expectedResult).toEqual([auditEvent, auditEvent2]);
      });

      it('should accept null and undefined values', () => {
        const auditEvent: IAuditEvent = sampleWithRequiredData;
        expectedResult = service.addAuditEventToCollectionIfMissing([], null, auditEvent, undefined);
        expect(expectedResult).toEqual([auditEvent]);
      });

      it('should return initial array if no AuditEvent is added', () => {
        const auditEventCollection: IAuditEvent[] = [sampleWithRequiredData];
        expectedResult = service.addAuditEventToCollectionIfMissing(auditEventCollection, undefined, null);
        expect(expectedResult).toEqual(auditEventCollection);
      });
    });

    describe('compareAuditEvent', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAuditEvent(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 16044 };
        const entity2 = null;

        const compareResult1 = service.compareAuditEvent(entity1, entity2);
        const compareResult2 = service.compareAuditEvent(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 16044 };
        const entity2 = { id: 32476 };

        const compareResult1 = service.compareAuditEvent(entity1, entity2);
        const compareResult2 = service.compareAuditEvent(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 16044 };
        const entity2 = { id: 16044 };

        const compareResult1 = service.compareAuditEvent(entity1, entity2);
        const compareResult2 = service.compareAuditEvent(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
