import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IGranthiSingh } from '../granthi-singh.model';
import { GranthiSinghService } from '../service/granthi-singh.service';

import { GranthiSinghFormService } from './granthi-singh-form.service';
import { GranthiSinghUpdate } from './granthi-singh-update';

describe('GranthiSingh Management Update Component', () => {
  let comp: GranthiSinghUpdate;
  let fixture: ComponentFixture<GranthiSinghUpdate>;
  let activatedRoute: ActivatedRoute;
  let granthiSinghFormService: GranthiSinghFormService;
  let granthiSinghService: GranthiSinghService;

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

    fixture = TestBed.createComponent(GranthiSinghUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    granthiSinghFormService = TestBed.inject(GranthiSinghFormService);
    granthiSinghService = TestBed.inject(GranthiSinghService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const granthiSingh: IGranthiSingh = { id: 21886 };

      activatedRoute.data = of({ granthiSingh });
      comp.ngOnInit();

      expect(comp.granthiSingh).toEqual(granthiSingh);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IGranthiSingh>();
      const granthiSingh = { id: 5935 };
      vitest.spyOn(granthiSinghFormService, 'getGranthiSingh').mockReturnValue(granthiSingh);
      vitest.spyOn(granthiSinghService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ granthiSingh });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(granthiSingh);
      saveSubject.complete();

      // THEN
      expect(granthiSinghFormService.getGranthiSingh).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(granthiSinghService.update).toHaveBeenCalledWith(expect.objectContaining(granthiSingh));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IGranthiSingh>();
      const granthiSingh = { id: 5935 };
      vitest.spyOn(granthiSinghFormService, 'getGranthiSingh').mockReturnValue({ id: null });
      vitest.spyOn(granthiSinghService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ granthiSingh: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(granthiSingh);
      saveSubject.complete();

      // THEN
      expect(granthiSinghFormService.getGranthiSingh).toHaveBeenCalled();
      expect(granthiSinghService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IGranthiSingh>();
      const granthiSingh = { id: 5935 };
      vitest.spyOn(granthiSinghService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ granthiSingh });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(granthiSinghService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
