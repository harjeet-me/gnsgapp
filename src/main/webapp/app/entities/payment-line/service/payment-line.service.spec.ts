import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IPaymentLine } from '../payment-line.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../payment-line.test-samples';

import { PaymentLineService, RestPaymentLine } from './payment-line.service';

const requireRestSample: RestPaymentLine = {
  ...sampleWithRequiredData,
  lineDate: sampleWithRequiredData.lineDate?.format(DATE_FORMAT),
};

describe('PaymentLine Service', () => {
  let service: PaymentLineService;
  let httpMock: HttpTestingController;
  let expectedResult: IPaymentLine | IPaymentLine[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PaymentLineService);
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

    it('should create a PaymentLine', () => {
      const paymentLine = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(paymentLine).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a PaymentLine', () => {
      const paymentLine = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(paymentLine).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a PaymentLine', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PaymentLine', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PaymentLine', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addPaymentLineToCollectionIfMissing', () => {
      it('should add a PaymentLine to an empty array', () => {
        const paymentLine: IPaymentLine = sampleWithRequiredData;
        expectedResult = service.addPaymentLineToCollectionIfMissing([], paymentLine);
        expect(expectedResult).toEqual([paymentLine]);
      });

      it('should not add a PaymentLine to an array that contains it', () => {
        const paymentLine: IPaymentLine = sampleWithRequiredData;
        const paymentLineCollection: IPaymentLine[] = [
          {
            ...paymentLine,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPaymentLineToCollectionIfMissing(paymentLineCollection, paymentLine);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PaymentLine to an array that doesn't contain it", () => {
        const paymentLine: IPaymentLine = sampleWithRequiredData;
        const paymentLineCollection: IPaymentLine[] = [sampleWithPartialData];
        expectedResult = service.addPaymentLineToCollectionIfMissing(paymentLineCollection, paymentLine);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(paymentLine);
      });

      it('should add only unique PaymentLine to an array', () => {
        const paymentLineArray: IPaymentLine[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const paymentLineCollection: IPaymentLine[] = [sampleWithRequiredData];
        expectedResult = service.addPaymentLineToCollectionIfMissing(paymentLineCollection, ...paymentLineArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const paymentLine: IPaymentLine = sampleWithRequiredData;
        const paymentLine2: IPaymentLine = sampleWithPartialData;
        expectedResult = service.addPaymentLineToCollectionIfMissing([], paymentLine, paymentLine2);
        expect(expectedResult).toEqual([paymentLine, paymentLine2]);
      });

      it('should accept null and undefined values', () => {
        const paymentLine: IPaymentLine = sampleWithRequiredData;
        expectedResult = service.addPaymentLineToCollectionIfMissing([], null, paymentLine, undefined);
        expect(expectedResult).toEqual([paymentLine]);
      });

      it('should return initial array if no PaymentLine is added', () => {
        const paymentLineCollection: IPaymentLine[] = [sampleWithRequiredData];
        expectedResult = service.addPaymentLineToCollectionIfMissing(paymentLineCollection, undefined, null);
        expect(expectedResult).toEqual(paymentLineCollection);
      });
    });

    describe('comparePaymentLine', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePaymentLine(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 14093 };
        const entity2 = null;

        const compareResult1 = service.comparePaymentLine(entity1, entity2);
        const compareResult2 = service.comparePaymentLine(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 14093 };
        const entity2 = { id: 32173 };

        const compareResult1 = service.comparePaymentLine(entity1, entity2);
        const compareResult2 = service.comparePaymentLine(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 14093 };
        const entity2 = { id: 14093 };

        const compareResult1 = service.comparePaymentLine(entity1, entity2);
        const compareResult2 = service.comparePaymentLine(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
