import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ICalendarViewSetting } from '../calendar-view-setting.model';
import {
  sampleWithFullData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithRequiredData,
} from '../calendar-view-setting.test-samples';

import { CalendarViewSettingService, RestCalendarViewSetting } from './calendar-view-setting.service';

const requireRestSample: RestCalendarViewSetting = {
  ...sampleWithRequiredData,
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('CalendarViewSetting Service', () => {
  let service: CalendarViewSettingService;
  let httpMock: HttpTestingController;
  let expectedResult: ICalendarViewSetting | ICalendarViewSetting[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(CalendarViewSettingService);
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

    it('should create a CalendarViewSetting', () => {
      const calendarViewSetting = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(calendarViewSetting).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a CalendarViewSetting', () => {
      const calendarViewSetting = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(calendarViewSetting).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a CalendarViewSetting', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of CalendarViewSetting', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a CalendarViewSetting', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addCalendarViewSettingToCollectionIfMissing', () => {
      it('should add a CalendarViewSetting to an empty array', () => {
        const calendarViewSetting: ICalendarViewSetting = sampleWithRequiredData;
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing([], calendarViewSetting);
        expect(expectedResult).toEqual([calendarViewSetting]);
      });

      it('should not add a CalendarViewSetting to an array that contains it', () => {
        const calendarViewSetting: ICalendarViewSetting = sampleWithRequiredData;
        const calendarViewSettingCollection: ICalendarViewSetting[] = [
          {
            ...calendarViewSetting,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing(calendarViewSettingCollection, calendarViewSetting);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a CalendarViewSetting to an array that doesn't contain it", () => {
        const calendarViewSetting: ICalendarViewSetting = sampleWithRequiredData;
        const calendarViewSettingCollection: ICalendarViewSetting[] = [sampleWithPartialData];
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing(calendarViewSettingCollection, calendarViewSetting);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(calendarViewSetting);
      });

      it('should add only unique CalendarViewSetting to an array', () => {
        const calendarViewSettingArray: ICalendarViewSetting[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const calendarViewSettingCollection: ICalendarViewSetting[] = [sampleWithRequiredData];
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing(calendarViewSettingCollection, ...calendarViewSettingArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const calendarViewSetting: ICalendarViewSetting = sampleWithRequiredData;
        const calendarViewSetting2: ICalendarViewSetting = sampleWithPartialData;
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing([], calendarViewSetting, calendarViewSetting2);
        expect(expectedResult).toEqual([calendarViewSetting, calendarViewSetting2]);
      });

      it('should accept null and undefined values', () => {
        const calendarViewSetting: ICalendarViewSetting = sampleWithRequiredData;
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing([], null, calendarViewSetting, undefined);
        expect(expectedResult).toEqual([calendarViewSetting]);
      });

      it('should return initial array if no CalendarViewSetting is added', () => {
        const calendarViewSettingCollection: ICalendarViewSetting[] = [sampleWithRequiredData];
        expectedResult = service.addCalendarViewSettingToCollectionIfMissing(calendarViewSettingCollection, undefined, null);
        expect(expectedResult).toEqual(calendarViewSettingCollection);
      });
    });

    describe('compareCalendarViewSetting', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareCalendarViewSetting(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 11218 };
        const entity2 = null;

        const compareResult1 = service.compareCalendarViewSetting(entity1, entity2);
        const compareResult2 = service.compareCalendarViewSetting(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 11218 };
        const entity2 = { id: 916 };

        const compareResult1 = service.compareCalendarViewSetting(entity1, entity2);
        const compareResult2 = service.compareCalendarViewSetting(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 11218 };
        const entity2 = { id: 11218 };

        const compareResult1 = service.compareCalendarViewSetting(entity1, entity2);
        const compareResult2 = service.compareCalendarViewSetting(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
