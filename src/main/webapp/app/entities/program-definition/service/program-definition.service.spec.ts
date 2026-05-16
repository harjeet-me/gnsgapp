import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IProgramDefinition } from '../program-definition.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../program-definition.test-samples';

import { ProgramDefinitionService } from './program-definition.service';

const requireRestSample: IProgramDefinition = {
  ...sampleWithRequiredData,
};

describe('ProgramDefinition Service', () => {
  let service: ProgramDefinitionService;
  let httpMock: HttpTestingController;
  let expectedResult: IProgramDefinition | IProgramDefinition[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ProgramDefinitionService);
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

    it('should create a ProgramDefinition', () => {
      const programDefinition = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(programDefinition).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ProgramDefinition', () => {
      const programDefinition = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(programDefinition).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ProgramDefinition', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ProgramDefinition', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ProgramDefinition', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests.length).toBe(1);
    });

    describe('addProgramDefinitionToCollectionIfMissing', () => {
      it('should add a ProgramDefinition to an empty array', () => {
        const programDefinition: IProgramDefinition = sampleWithRequiredData;
        expectedResult = service.addProgramDefinitionToCollectionIfMissing([], programDefinition);
        expect(expectedResult).toEqual([programDefinition]);
      });

      it('should not add a ProgramDefinition to an array that contains it', () => {
        const programDefinition: IProgramDefinition = sampleWithRequiredData;
        const programDefinitionCollection: IProgramDefinition[] = [
          {
            ...programDefinition,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addProgramDefinitionToCollectionIfMissing(programDefinitionCollection, programDefinition);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ProgramDefinition to an array that doesn't contain it", () => {
        const programDefinition: IProgramDefinition = sampleWithRequiredData;
        const programDefinitionCollection: IProgramDefinition[] = [sampleWithPartialData];
        expectedResult = service.addProgramDefinitionToCollectionIfMissing(programDefinitionCollection, programDefinition);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(programDefinition);
      });

      it('should add only unique ProgramDefinition to an array', () => {
        const programDefinitionArray: IProgramDefinition[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const programDefinitionCollection: IProgramDefinition[] = [sampleWithRequiredData];
        expectedResult = service.addProgramDefinitionToCollectionIfMissing(programDefinitionCollection, ...programDefinitionArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const programDefinition: IProgramDefinition = sampleWithRequiredData;
        const programDefinition2: IProgramDefinition = sampleWithPartialData;
        expectedResult = service.addProgramDefinitionToCollectionIfMissing([], programDefinition, programDefinition2);
        expect(expectedResult).toEqual([programDefinition, programDefinition2]);
      });

      it('should accept null and undefined values', () => {
        const programDefinition: IProgramDefinition = sampleWithRequiredData;
        expectedResult = service.addProgramDefinitionToCollectionIfMissing([], null, programDefinition, undefined);
        expect(expectedResult).toEqual([programDefinition]);
      });

      it('should return initial array if no ProgramDefinition is added', () => {
        const programDefinitionCollection: IProgramDefinition[] = [sampleWithRequiredData];
        expectedResult = service.addProgramDefinitionToCollectionIfMissing(programDefinitionCollection, undefined, null);
        expect(expectedResult).toEqual(programDefinitionCollection);
      });
    });

    describe('compareProgramDefinition', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareProgramDefinition(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 21350 };
        const entity2 = null;

        const compareResult1 = service.compareProgramDefinition(entity1, entity2);
        const compareResult2 = service.compareProgramDefinition(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 21350 };
        const entity2 = { id: 18535 };

        const compareResult1 = service.compareProgramDefinition(entity1, entity2);
        const compareResult2 = service.compareProgramDefinition(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 21350 };
        const entity2 = { id: 21350 };

        const compareResult1 = service.compareProgramDefinition(entity1, entity2);
        const compareResult2 = service.compareProgramDefinition(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
