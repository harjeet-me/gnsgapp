import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { IGranthiPortalPreference } from '../granthi-portal-preference.model';
import { GranthiPortalPreferenceService } from '../service/granthi-portal-preference.service';

import { GranthiPortalPreferenceFormService } from './granthi-portal-preference-form.service';
import { GranthiPortalPreferenceUpdate } from './granthi-portal-preference-update';

describe('GranthiPortalPreference Management Update Component', () => {
  let comp: GranthiPortalPreferenceUpdate;
  let fixture: ComponentFixture<GranthiPortalPreferenceUpdate>;
  let activatedRoute: ActivatedRoute;
  let granthiPortalPreferenceFormService: GranthiPortalPreferenceFormService;
  let granthiPortalPreferenceService: GranthiPortalPreferenceService;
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

    fixture = TestBed.createComponent(GranthiPortalPreferenceUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    granthiPortalPreferenceFormService = TestBed.inject(GranthiPortalPreferenceFormService);
    granthiPortalPreferenceService = TestBed.inject(GranthiPortalPreferenceService);
    granthiSinghService = TestBed.inject(GranthiSinghService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call GranthiSingh query and add missing value', () => {
      const granthiPortalPreference: IGranthiPortalPreference = { id: 16177 };
      const granthi: IGranthiSingh = { id: 5935 };
      granthiPortalPreference.granthi = granthi;

      const granthiSinghCollection: IGranthiSingh[] = [{ id: 5935 }];
      vitest.spyOn(granthiSinghService, 'query').mockReturnValue(of(new HttpResponse({ body: granthiSinghCollection })));
      const additionalGranthiSinghs = [granthi];
      const expectedCollection: IGranthiSingh[] = [...additionalGranthiSinghs, ...granthiSinghCollection];
      vitest.spyOn(granthiSinghService, 'addGranthiSinghToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ granthiPortalPreference });
      comp.ngOnInit();

      expect(granthiSinghService.query).toHaveBeenCalled();
      expect(granthiSinghService.addGranthiSinghToCollectionIfMissing).toHaveBeenCalledWith(
        granthiSinghCollection,
        ...additionalGranthiSinghs.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.granthiSinghsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const granthiPortalPreference: IGranthiPortalPreference = { id: 16177 };
      const granthi: IGranthiSingh = { id: 5935 };
      granthiPortalPreference.granthi = granthi;

      activatedRoute.data = of({ granthiPortalPreference });
      comp.ngOnInit();

      expect(comp.granthiSinghsSharedCollection()).toContainEqual(granthi);
      expect(comp.granthiPortalPreference).toEqual(granthiPortalPreference);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IGranthiPortalPreference>();
      const granthiPortalPreference = { id: 26417 };
      vitest.spyOn(granthiPortalPreferenceFormService, 'getGranthiPortalPreference').mockReturnValue(granthiPortalPreference);
      vitest.spyOn(granthiPortalPreferenceService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ granthiPortalPreference });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(granthiPortalPreference);
      saveSubject.complete();

      // THEN
      expect(granthiPortalPreferenceFormService.getGranthiPortalPreference).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(granthiPortalPreferenceService.update).toHaveBeenCalledWith(expect.objectContaining(granthiPortalPreference));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IGranthiPortalPreference>();
      const granthiPortalPreference = { id: 26417 };
      vitest.spyOn(granthiPortalPreferenceFormService, 'getGranthiPortalPreference').mockReturnValue({ id: null });
      vitest.spyOn(granthiPortalPreferenceService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ granthiPortalPreference: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(granthiPortalPreference);
      saveSubject.complete();

      // THEN
      expect(granthiPortalPreferenceFormService.getGranthiPortalPreference).toHaveBeenCalled();
      expect(granthiPortalPreferenceService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IGranthiPortalPreference>();
      const granthiPortalPreference = { id: 26417 };
      vitest.spyOn(granthiPortalPreferenceService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ granthiPortalPreference });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(granthiPortalPreferenceService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareGranthiSingh', () => {
      it('should forward to granthiSinghService', () => {
        const entity = { id: 5935 };
        const entity2 = { id: 21886 };
        vitest.spyOn(granthiSinghService, 'compareGranthiSingh');
        comp.compareGranthiSingh(entity, entity2);
        expect(granthiSinghService.compareGranthiSingh).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
