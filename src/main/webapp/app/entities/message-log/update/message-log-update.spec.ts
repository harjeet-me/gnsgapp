import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IMessageLog } from '../message-log.model';
import { MessageLogService } from '../service/message-log.service';

import { MessageLogFormService } from './message-log-form.service';
import { MessageLogUpdate } from './message-log-update';

describe('MessageLog Management Update Component', () => {
  let comp: MessageLogUpdate;
  let fixture: ComponentFixture<MessageLogUpdate>;
  let activatedRoute: ActivatedRoute;
  let messageLogFormService: MessageLogFormService;
  let messageLogService: MessageLogService;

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

    fixture = TestBed.createComponent(MessageLogUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    messageLogFormService = TestBed.inject(MessageLogFormService);
    messageLogService = TestBed.inject(MessageLogService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const messageLog: IMessageLog = { id: 4793 };

      activatedRoute.data = of({ messageLog });
      comp.ngOnInit();

      expect(comp.messageLog).toEqual(messageLog);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IMessageLog>();
      const messageLog = { id: 22961 };
      vitest.spyOn(messageLogFormService, 'getMessageLog').mockReturnValue(messageLog);
      vitest.spyOn(messageLogService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ messageLog });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(messageLog);
      saveSubject.complete();

      // THEN
      expect(messageLogFormService.getMessageLog).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(messageLogService.update).toHaveBeenCalledWith(expect.objectContaining(messageLog));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IMessageLog>();
      const messageLog = { id: 22961 };
      vitest.spyOn(messageLogFormService, 'getMessageLog').mockReturnValue({ id: null });
      vitest.spyOn(messageLogService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ messageLog: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(messageLog);
      saveSubject.complete();

      // THEN
      expect(messageLogFormService.getMessageLog).toHaveBeenCalled();
      expect(messageLogService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IMessageLog>();
      const messageLog = { id: 22961 };
      vitest.spyOn(messageLogService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ messageLog });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(messageLogService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
