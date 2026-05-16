import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IProgramDefinition } from '../program-definition.model';
import { ProgramDefinitionService } from '../service/program-definition.service';

import { ProgramDefinitionFormService } from './program-definition-form.service';
import { ProgramDefinitionUpdate } from './program-definition-update';

describe('ProgramDefinition Management Update Component', () => {
  let comp: ProgramDefinitionUpdate;
  let fixture: ComponentFixture<ProgramDefinitionUpdate>;
  let activatedRoute: ActivatedRoute;
  let programDefinitionFormService: ProgramDefinitionFormService;
  let programDefinitionService: ProgramDefinitionService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(ProgramDefinitionUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    programDefinitionFormService = TestBed.inject(ProgramDefinitionFormService);
    programDefinitionService = TestBed.inject(ProgramDefinitionService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const programDefinition: IProgramDefinition = { id: 18535 };

      activatedRoute.data = of({ programDefinition });
      comp.ngOnInit();

      expect(comp.programDefinition).toEqual(programDefinition);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IProgramDefinition>();
      const programDefinition = { id: 21350 };
      vitest.spyOn(programDefinitionFormService, 'getProgramDefinition').mockReturnValue(programDefinition);
      vitest.spyOn(programDefinitionService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ programDefinition });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(programDefinition);
      saveSubject.complete();

      // THEN
      expect(programDefinitionFormService.getProgramDefinition).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(programDefinitionService.update).toHaveBeenCalledWith(expect.objectContaining(programDefinition));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IProgramDefinition>();
      const programDefinition = { id: 21350 };
      vitest.spyOn(programDefinitionFormService, 'getProgramDefinition').mockReturnValue({ id: null });
      vitest.spyOn(programDefinitionService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ programDefinition: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(programDefinition);
      saveSubject.complete();

      // THEN
      expect(programDefinitionFormService.getProgramDefinition).toHaveBeenCalled();
      expect(programDefinitionService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IProgramDefinition>();
      const programDefinition = { id: 21350 };
      vitest.spyOn(programDefinitionService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ programDefinition });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(programDefinitionService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
