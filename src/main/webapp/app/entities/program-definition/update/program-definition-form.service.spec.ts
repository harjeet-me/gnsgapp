import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../program-definition.test-samples';

import { ProgramDefinitionFormService } from './program-definition-form.service';

describe('ProgramDefinition Form Service', () => {
  let service: ProgramDefinitionFormService;

  beforeEach(() => {
    service = TestBed.inject(ProgramDefinitionFormService);
  });

  describe('Service methods', () => {
    describe('createProgramDefinitionFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createProgramDefinitionFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            category: expect.any(Object),
            nameEnglish: expect.any(Object),
            namePunjabi: expect.any(Object),
            defaultDurationMinutes: expect.any(Object),
            defaultRate: expect.any(Object),
            active: expect.any(Object),
            notes: expect.any(Object),
          }),
        );
      });

      it('passing IProgramDefinition should create a new form with FormGroup', () => {
        const formGroup = service.createProgramDefinitionFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            category: expect.any(Object),
            nameEnglish: expect.any(Object),
            namePunjabi: expect.any(Object),
            defaultDurationMinutes: expect.any(Object),
            defaultRate: expect.any(Object),
            active: expect.any(Object),
            notes: expect.any(Object),
          }),
        );
      });
    });

    describe('getProgramDefinition', () => {
      it('should return NewProgramDefinition for default ProgramDefinition initial value', () => {
        const formGroup = service.createProgramDefinitionFormGroup(sampleWithNewData);

        const programDefinition = service.getProgramDefinition(formGroup);

        expect(programDefinition).toMatchObject(sampleWithNewData);
      });

      it('should return NewProgramDefinition for empty ProgramDefinition initial value', () => {
        const formGroup = service.createProgramDefinitionFormGroup();

        const programDefinition = service.getProgramDefinition(formGroup);

        expect(programDefinition).toMatchObject({});
      });

      it('should return IProgramDefinition', () => {
        const formGroup = service.createProgramDefinitionFormGroup(sampleWithRequiredData);

        const programDefinition = service.getProgramDefinition(formGroup);

        expect(programDefinition).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IProgramDefinition should not enable id FormControl', () => {
        const formGroup = service.createProgramDefinitionFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewProgramDefinition should disable id FormControl', () => {
        const formGroup = service.createProgramDefinitionFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
