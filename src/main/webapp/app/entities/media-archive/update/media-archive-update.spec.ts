import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IMediaArchive } from '../media-archive.model';
import { MediaArchiveService } from '../service/media-archive.service';

import { MediaArchiveFormService } from './media-archive-form.service';
import { MediaArchiveUpdate } from './media-archive-update';

describe('MediaArchive Management Update Component', () => {
  let comp: MediaArchiveUpdate;
  let fixture: ComponentFixture<MediaArchiveUpdate>;
  let activatedRoute: ActivatedRoute;
  let mediaArchiveFormService: MediaArchiveFormService;
  let mediaArchiveService: MediaArchiveService;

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

    fixture = TestBed.createComponent(MediaArchiveUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    mediaArchiveFormService = TestBed.inject(MediaArchiveFormService);
    mediaArchiveService = TestBed.inject(MediaArchiveService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const mediaArchive: IMediaArchive = { id: 29299 };

      activatedRoute.data = of({ mediaArchive });
      comp.ngOnInit();

      expect(comp.mediaArchive).toEqual(mediaArchive);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IMediaArchive>();
      const mediaArchive = { id: 4407 };
      vitest.spyOn(mediaArchiveFormService, 'getMediaArchive').mockReturnValue(mediaArchive);
      vitest.spyOn(mediaArchiveService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ mediaArchive });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(mediaArchive);
      saveSubject.complete();

      // THEN
      expect(mediaArchiveFormService.getMediaArchive).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(mediaArchiveService.update).toHaveBeenCalledWith(expect.objectContaining(mediaArchive));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IMediaArchive>();
      const mediaArchive = { id: 4407 };
      vitest.spyOn(mediaArchiveFormService, 'getMediaArchive').mockReturnValue({ id: null });
      vitest.spyOn(mediaArchiveService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ mediaArchive: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(mediaArchive);
      saveSubject.complete();

      // THEN
      expect(mediaArchiveFormService.getMediaArchive).toHaveBeenCalled();
      expect(mediaArchiveService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IMediaArchive>();
      const mediaArchive = { id: 4407 };
      vitest.spyOn(mediaArchiveService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ mediaArchive });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(mediaArchiveService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
