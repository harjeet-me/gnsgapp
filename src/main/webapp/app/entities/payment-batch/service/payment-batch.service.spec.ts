import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IPaymentBatch } from '../payment-batch.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../payment-batch.test-samples';

import { PaymentBatchService, RestPaymentBatch } from './payment-batch.service';

const requireRestSample: RestPaymentBatch = {
  ...sampleWithRequiredData,
  periodStartDate: sampleWithRequiredData.periodStartDate?.format(DATE_FORMAT),
  periodEndDate: sampleWithRequiredData.periodEndDate?.format(DATE_FORMAT),
  approvedDate: sampleWithRequiredData.approvedDate?.toJSON(),
  paidDate: sampleWithRequiredData.paidDate?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
  lastModifiedDate: sampleWithRequiredData.lastModifiedDate?.toJSON(),
};

describe('PaymentBatch Service', () => {
  let service: PaymentBatchService;
  let httpMock: HttpTestingController;
  let expectedResult: IPaymentBatch | IPaymentBatch[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PaymentBatchService);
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

    it('should create a PaymentBatch', () => {
      const paymentBatch = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(paymentBatch).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a PaymentBatch', () => {
      const paymentBatch = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(paymentBatch).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a PaymentBatch', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PaymentBatch', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PaymentBatch', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addPaymentBatchToCollectionIfMissing', () => {
      it('should add a PaymentBatch to an empty array', () => {
        const paymentBatch: IPaymentBatch = sampleWithRequiredData;
        expectedResult = service.addPaymentBatchToCollectionIfMissing([], paymentBatch);
        expect(expectedResult).toEqual([paymentBatch]);
      });

      it('should not add a PaymentBatch to an array that contains it', () => {
        const paymentBatch: IPaymentBatch = sampleWithRequiredData;
        const paymentBatchCollection: IPaymentBatch[] = [
          {
            ...paymentBatch,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPaymentBatchToCollectionIfMissing(paymentBatchCollection, paymentBatch);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PaymentBatch to an array that doesn't contain it", () => {
        const paymentBatch: IPaymentBatch = sampleWithRequiredData;
        const paymentBatchCollection: IPaymentBatch[] = [sampleWithPartialData];
        expectedResult = service.addPaymentBatchToCollectionIfMissing(paymentBatchCollection, paymentBatch);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(paymentBatch);
      });

      it('should add only unique PaymentBatch to an array', () => {
        const paymentBatchArray: IPaymentBatch[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const paymentBatchCollection: IPaymentBatch[] = [sampleWithRequiredData];
        expectedResult = service.addPaymentBatchToCollectionIfMissing(paymentBatchCollection, ...paymentBatchArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const paymentBatch: IPaymentBatch = sampleWithRequiredData;
        const paymentBatch2: IPaymentBatch = sampleWithPartialData;
        expectedResult = service.addPaymentBatchToCollectionIfMissing([], paymentBatch, paymentBatch2);
        expect(expectedResult).toEqual([paymentBatch, paymentBatch2]);
      });

      it('should accept null and undefined values', () => {
        const paymentBatch: IPaymentBatch = sampleWithRequiredData;
        expectedResult = service.addPaymentBatchToCollectionIfMissing([], null, paymentBatch, undefined);
        expect(expectedResult).toEqual([paymentBatch]);
      });

      it('should return initial array if no PaymentBatch is added', () => {
        const paymentBatchCollection: IPaymentBatch[] = [sampleWithRequiredData];
        expectedResult = service.addPaymentBatchToCollectionIfMissing(paymentBatchCollection, undefined, null);
        expect(expectedResult).toEqual(paymentBatchCollection);
      });
    });

    describe('comparePaymentBatch', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePaymentBatch(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 14878 };
        const entity2 = null;

        const compareResult1 = service.comparePaymentBatch(entity1, entity2);
        const compareResult2 = service.comparePaymentBatch(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 14878 };
        const entity2 = { id: 28460 };

        const compareResult1 = service.comparePaymentBatch(entity1, entity2);
        const compareResult2 = service.comparePaymentBatch(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 14878 };
        const entity2 = { id: 14878 };

        const compareResult1 = service.comparePaymentBatch(entity1, entity2);
        const compareResult2 = service.comparePaymentBatch(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
