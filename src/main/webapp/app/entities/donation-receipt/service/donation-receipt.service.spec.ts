import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IDonationReceipt } from '../donation-receipt.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../donation-receipt.test-samples';

import { DonationReceiptService, RestDonationReceipt } from './donation-receipt.service';

const requireRestSample: RestDonationReceipt = {
  ...sampleWithRequiredData,
  donationDate: sampleWithRequiredData.donationDate?.format(DATE_FORMAT),
  emailedAt: sampleWithRequiredData.emailedAt?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('DonationReceipt Service', () => {
  let service: DonationReceiptService;
  let httpMock: HttpTestingController;
  let expectedResult: IDonationReceipt | IDonationReceipt[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DonationReceiptService);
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

    it('should create a DonationReceipt', () => {
      const donationReceipt = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(donationReceipt).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a DonationReceipt', () => {
      const donationReceipt = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(donationReceipt).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a DonationReceipt', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of DonationReceipt', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a DonationReceipt', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addDonationReceiptToCollectionIfMissing', () => {
      it('should add a DonationReceipt to an empty array', () => {
        const donationReceipt: IDonationReceipt = sampleWithRequiredData;
        expectedResult = service.addDonationReceiptToCollectionIfMissing([], donationReceipt);
        expect(expectedResult).toEqual([donationReceipt]);
      });

      it('should not add a DonationReceipt to an array that contains it', () => {
        const donationReceipt: IDonationReceipt = sampleWithRequiredData;
        const donationReceiptCollection: IDonationReceipt[] = [
          {
            ...donationReceipt,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDonationReceiptToCollectionIfMissing(donationReceiptCollection, donationReceipt);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a DonationReceipt to an array that doesn't contain it", () => {
        const donationReceipt: IDonationReceipt = sampleWithRequiredData;
        const donationReceiptCollection: IDonationReceipt[] = [sampleWithPartialData];
        expectedResult = service.addDonationReceiptToCollectionIfMissing(donationReceiptCollection, donationReceipt);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(donationReceipt);
      });

      it('should add only unique DonationReceipt to an array', () => {
        const donationReceiptArray: IDonationReceipt[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const donationReceiptCollection: IDonationReceipt[] = [sampleWithRequiredData];
        expectedResult = service.addDonationReceiptToCollectionIfMissing(donationReceiptCollection, ...donationReceiptArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const donationReceipt: IDonationReceipt = sampleWithRequiredData;
        const donationReceipt2: IDonationReceipt = sampleWithPartialData;
        expectedResult = service.addDonationReceiptToCollectionIfMissing([], donationReceipt, donationReceipt2);
        expect(expectedResult).toEqual([donationReceipt, donationReceipt2]);
      });

      it('should accept null and undefined values', () => {
        const donationReceipt: IDonationReceipt = sampleWithRequiredData;
        expectedResult = service.addDonationReceiptToCollectionIfMissing([], null, donationReceipt, undefined);
        expect(expectedResult).toEqual([donationReceipt]);
      });

      it('should return initial array if no DonationReceipt is added', () => {
        const donationReceiptCollection: IDonationReceipt[] = [sampleWithRequiredData];
        expectedResult = service.addDonationReceiptToCollectionIfMissing(donationReceiptCollection, undefined, null);
        expect(expectedResult).toEqual(donationReceiptCollection);
      });
    });

    describe('compareDonationReceipt', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDonationReceipt(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 7768 };
        const entity2 = null;

        const compareResult1 = service.compareDonationReceipt(entity1, entity2);
        const compareResult2 = service.compareDonationReceipt(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 7768 };
        const entity2 = { id: 9014 };

        const compareResult1 = service.compareDonationReceipt(entity1, entity2);
        const compareResult2 = service.compareDonationReceipt(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 7768 };
        const entity2 = { id: 7768 };

        const compareResult1 = service.compareDonationReceipt(entity1, entity2);
        const compareResult2 = service.compareDonationReceipt(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
