import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAuditEvent } from '../audit-event.model';
import { AuditEventService } from '../service/audit-event.service';

import { AuditEventFormService } from './audit-event-form.service';
import { AuditEventUpdate } from './audit-event-update';

describe('AuditEvent Management Update Component', () => {
  let comp: AuditEventUpdate;
  let fixture: ComponentFixture<AuditEventUpdate>;
  let activatedRoute: ActivatedRoute;
  let auditEventFormService: AuditEventFormService;
  let auditEventService: AuditEventService;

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

    fixture = TestBed.createComponent(AuditEventUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    auditEventFormService = TestBed.inject(AuditEventFormService);
    auditEventService = TestBed.inject(AuditEventService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const auditEvent: IAuditEvent = { id: 32476 };

      activatedRoute.data = of({ auditEvent });
      comp.ngOnInit();

      expect(comp.auditEvent).toEqual(auditEvent);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAuditEvent>();
      const auditEvent = { id: 16044 };
      vitest.spyOn(auditEventFormService, 'getAuditEvent').mockReturnValue(auditEvent);
      vitest.spyOn(auditEventService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ auditEvent });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(auditEvent);
      saveSubject.complete();

      // THEN
      expect(auditEventFormService.getAuditEvent).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(auditEventService.update).toHaveBeenCalledWith(expect.objectContaining(auditEvent));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAuditEvent>();
      const auditEvent = { id: 16044 };
      vitest.spyOn(auditEventFormService, 'getAuditEvent').mockReturnValue({ id: null });
      vitest.spyOn(auditEventService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ auditEvent: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(auditEvent);
      saveSubject.complete();

      // THEN
      expect(auditEventFormService.getAuditEvent).toHaveBeenCalled();
      expect(auditEventService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IAuditEvent>();
      const auditEvent = { id: 16044 };
      vitest.spyOn(auditEventService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ auditEvent });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(auditEventService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
