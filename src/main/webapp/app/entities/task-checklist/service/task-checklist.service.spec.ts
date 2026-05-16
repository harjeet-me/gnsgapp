import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ITaskChecklist } from '../task-checklist.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../task-checklist.test-samples';

import { RestTaskChecklist, TaskChecklistService } from './task-checklist.service';

const requireRestSample: RestTaskChecklist = {
  ...sampleWithRequiredData,
  dueDate: sampleWithRequiredData.dueDate?.format(DATE_FORMAT),
  completedAt: sampleWithRequiredData.completedAt?.toJSON(),
  createdDate: sampleWithRequiredData.createdDate?.toJSON(),
};

describe('TaskChecklist Service', () => {
  let service: TaskChecklistService;
  let httpMock: HttpTestingController;
  let expectedResult: ITaskChecklist | ITaskChecklist[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(TaskChecklistService);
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

    it('should create a TaskChecklist', () => {
      const taskChecklist = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(taskChecklist).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a TaskChecklist', () => {
      const taskChecklist = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(taskChecklist).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a TaskChecklist', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of TaskChecklist', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a TaskChecklist', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addTaskChecklistToCollectionIfMissing', () => {
      it('should add a TaskChecklist to an empty array', () => {
        const taskChecklist: ITaskChecklist = sampleWithRequiredData;
        expectedResult = service.addTaskChecklistToCollectionIfMissing([], taskChecklist);
        expect(expectedResult).toEqual([taskChecklist]);
      });

      it('should not add a TaskChecklist to an array that contains it', () => {
        const taskChecklist: ITaskChecklist = sampleWithRequiredData;
        const taskChecklistCollection: ITaskChecklist[] = [
          {
            ...taskChecklist,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addTaskChecklistToCollectionIfMissing(taskChecklistCollection, taskChecklist);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a TaskChecklist to an array that doesn't contain it", () => {
        const taskChecklist: ITaskChecklist = sampleWithRequiredData;
        const taskChecklistCollection: ITaskChecklist[] = [sampleWithPartialData];
        expectedResult = service.addTaskChecklistToCollectionIfMissing(taskChecklistCollection, taskChecklist);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(taskChecklist);
      });

      it('should add only unique TaskChecklist to an array', () => {
        const taskChecklistArray: ITaskChecklist[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const taskChecklistCollection: ITaskChecklist[] = [sampleWithRequiredData];
        expectedResult = service.addTaskChecklistToCollectionIfMissing(taskChecklistCollection, ...taskChecklistArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const taskChecklist: ITaskChecklist = sampleWithRequiredData;
        const taskChecklist2: ITaskChecklist = sampleWithPartialData;
        expectedResult = service.addTaskChecklistToCollectionIfMissing([], taskChecklist, taskChecklist2);
        expect(expectedResult).toEqual([taskChecklist, taskChecklist2]);
      });

      it('should accept null and undefined values', () => {
        const taskChecklist: ITaskChecklist = sampleWithRequiredData;
        expectedResult = service.addTaskChecklistToCollectionIfMissing([], null, taskChecklist, undefined);
        expect(expectedResult).toEqual([taskChecklist]);
      });

      it('should return initial array if no TaskChecklist is added', () => {
        const taskChecklistCollection: ITaskChecklist[] = [sampleWithRequiredData];
        expectedResult = service.addTaskChecklistToCollectionIfMissing(taskChecklistCollection, undefined, null);
        expect(expectedResult).toEqual(taskChecklistCollection);
      });
    });

    describe('compareTaskChecklist', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareTaskChecklist(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 26935 };
        const entity2 = null;

        const compareResult1 = service.compareTaskChecklist(entity1, entity2);
        const compareResult2 = service.compareTaskChecklist(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 26935 };
        const entity2 = { id: 13316 };

        const compareResult1 = service.compareTaskChecklist(entity1, entity2);
        const compareResult2 = service.compareTaskChecklist(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 26935 };
        const entity2 = { id: 26935 };

        const compareResult1 = service.compareTaskChecklist(entity1, entity2);
        const compareResult2 = service.compareTaskChecklist(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
