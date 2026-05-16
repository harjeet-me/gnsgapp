import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IPaymentBatch } from '../payment-batch.model';
import { PaymentBatchService } from '../service/payment-batch.service';

import { PaymentBatchFormService } from './payment-batch-form.service';
import { PaymentBatchUpdate } from './payment-batch-update';

describe('PaymentBatch Management Update Component', () => {
  let comp: PaymentBatchUpdate;
  let fixture: ComponentFixture<PaymentBatchUpdate>;
  let activatedRoute: ActivatedRoute;
  let paymentBatchFormService: PaymentBatchFormService;
  let paymentBatchService: PaymentBatchService;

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

    fixture = TestBed.createComponent(PaymentBatchUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    paymentBatchFormService = TestBed.inject(PaymentBatchFormService);
    paymentBatchService = TestBed.inject(PaymentBatchService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const paymentBatch: IPaymentBatch = { id: 28460 };

      activatedRoute.data = of({ paymentBatch });
      comp.ngOnInit();

      expect(comp.paymentBatch).toEqual(paymentBatch);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPaymentBatch>();
      const paymentBatch = { id: 14878 };
      vitest.spyOn(paymentBatchFormService, 'getPaymentBatch').mockReturnValue(paymentBatch);
      vitest.spyOn(paymentBatchService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentBatch });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(paymentBatch);
      saveSubject.complete();

      // THEN
      expect(paymentBatchFormService.getPaymentBatch).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(paymentBatchService.update).toHaveBeenCalledWith(expect.objectContaining(paymentBatch));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPaymentBatch>();
      const paymentBatch = { id: 14878 };
      vitest.spyOn(paymentBatchFormService, 'getPaymentBatch').mockReturnValue({ id: null });
      vitest.spyOn(paymentBatchService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentBatch: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(paymentBatch);
      saveSubject.complete();

      // THEN
      expect(paymentBatchFormService.getPaymentBatch).toHaveBeenCalled();
      expect(paymentBatchService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IPaymentBatch>();
      const paymentBatch = { id: 14878 };
      vitest.spyOn(paymentBatchService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentBatch });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(paymentBatchService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
