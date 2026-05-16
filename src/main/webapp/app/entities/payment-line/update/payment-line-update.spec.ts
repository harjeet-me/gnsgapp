import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { IPaymentBatch } from 'app/entities/payment-batch/payment-batch.model';
import { PaymentBatchService } from 'app/entities/payment-batch/service/payment-batch.service';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';
import { RosterDutyService } from 'app/entities/roster-duty/service/roster-duty.service';
import { IPaymentLine } from '../payment-line.model';
import { PaymentLineService } from '../service/payment-line.service';

import { PaymentLineFormService } from './payment-line-form.service';
import { PaymentLineUpdate } from './payment-line-update';

describe('PaymentLine Management Update Component', () => {
  let comp: PaymentLineUpdate;
  let fixture: ComponentFixture<PaymentLineUpdate>;
  let activatedRoute: ActivatedRoute;
  let paymentLineFormService: PaymentLineFormService;
  let paymentLineService: PaymentLineService;
  let paymentBatchService: PaymentBatchService;
  let granthiSinghService: GranthiSinghService;
  let rosterDutyService: RosterDutyService;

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

    fixture = TestBed.createComponent(PaymentLineUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    paymentLineFormService = TestBed.inject(PaymentLineFormService);
    paymentLineService = TestBed.inject(PaymentLineService);
    paymentBatchService = TestBed.inject(PaymentBatchService);
    granthiSinghService = TestBed.inject(GranthiSinghService);
    rosterDutyService = TestBed.inject(RosterDutyService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call PaymentBatch query and add missing value', () => {
      const paymentLine: IPaymentLine = { id: 32173 };
      const paymentBatch: IPaymentBatch = { id: 14878 };
      paymentLine.paymentBatch = paymentBatch;

      const paymentBatchCollection: IPaymentBatch[] = [{ id: 14878 }];
      vitest.spyOn(paymentBatchService, 'query').mockReturnValue(of(new HttpResponse({ body: paymentBatchCollection })));
      const additionalPaymentBatches = [paymentBatch];
      const expectedCollection: IPaymentBatch[] = [...additionalPaymentBatches, ...paymentBatchCollection];
      vitest.spyOn(paymentBatchService, 'addPaymentBatchToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ paymentLine });
      comp.ngOnInit();

      expect(paymentBatchService.query).toHaveBeenCalled();
      expect(paymentBatchService.addPaymentBatchToCollectionIfMissing).toHaveBeenCalledWith(
        paymentBatchCollection,
        ...additionalPaymentBatches.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.paymentBatchesSharedCollection()).toEqual(expectedCollection);
    });

    it('should call GranthiSingh query and add missing value', () => {
      const paymentLine: IPaymentLine = { id: 32173 };
      const granthi: IGranthiSingh = { id: 5935 };
      paymentLine.granthi = granthi;

      const granthiSinghCollection: IGranthiSingh[] = [{ id: 5935 }];
      vitest.spyOn(granthiSinghService, 'query').mockReturnValue(of(new HttpResponse({ body: granthiSinghCollection })));
      const additionalGranthiSinghs = [granthi];
      const expectedCollection: IGranthiSingh[] = [...additionalGranthiSinghs, ...granthiSinghCollection];
      vitest.spyOn(granthiSinghService, 'addGranthiSinghToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ paymentLine });
      comp.ngOnInit();

      expect(granthiSinghService.query).toHaveBeenCalled();
      expect(granthiSinghService.addGranthiSinghToCollectionIfMissing).toHaveBeenCalledWith(
        granthiSinghCollection,
        ...additionalGranthiSinghs.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.granthiSinghsSharedCollection()).toEqual(expectedCollection);
    });

    it('should call RosterDuty query and add missing value', () => {
      const paymentLine: IPaymentLine = { id: 32173 };
      const rosterDuty: IRosterDuty = { id: 24420 };
      paymentLine.rosterDuty = rosterDuty;

      const rosterDutyCollection: IRosterDuty[] = [{ id: 24420 }];
      vitest.spyOn(rosterDutyService, 'query').mockReturnValue(of(new HttpResponse({ body: rosterDutyCollection })));
      const additionalRosterDuties = [rosterDuty];
      const expectedCollection: IRosterDuty[] = [...additionalRosterDuties, ...rosterDutyCollection];
      vitest.spyOn(rosterDutyService, 'addRosterDutyToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ paymentLine });
      comp.ngOnInit();

      expect(rosterDutyService.query).toHaveBeenCalled();
      expect(rosterDutyService.addRosterDutyToCollectionIfMissing).toHaveBeenCalledWith(
        rosterDutyCollection,
        ...additionalRosterDuties.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.rosterDutiesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const paymentLine: IPaymentLine = { id: 32173 };
      const paymentBatch: IPaymentBatch = { id: 14878 };
      paymentLine.paymentBatch = paymentBatch;
      const granthi: IGranthiSingh = { id: 5935 };
      paymentLine.granthi = granthi;
      const rosterDuty: IRosterDuty = { id: 24420 };
      paymentLine.rosterDuty = rosterDuty;

      activatedRoute.data = of({ paymentLine });
      comp.ngOnInit();

      expect(comp.paymentBatchesSharedCollection()).toContainEqual(paymentBatch);
      expect(comp.granthiSinghsSharedCollection()).toContainEqual(granthi);
      expect(comp.rosterDutiesSharedCollection()).toContainEqual(rosterDuty);
      expect(comp.paymentLine).toEqual(paymentLine);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPaymentLine>();
      const paymentLine = { id: 14093 };
      vitest.spyOn(paymentLineFormService, 'getPaymentLine').mockReturnValue(paymentLine);
      vitest.spyOn(paymentLineService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentLine });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(paymentLine);
      saveSubject.complete();

      // THEN
      expect(paymentLineFormService.getPaymentLine).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(paymentLineService.update).toHaveBeenCalledWith(expect.objectContaining(paymentLine));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPaymentLine>();
      const paymentLine = { id: 14093 };
      vitest.spyOn(paymentLineFormService, 'getPaymentLine').mockReturnValue({ id: null });
      vitest.spyOn(paymentLineService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentLine: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(paymentLine);
      saveSubject.complete();

      // THEN
      expect(paymentLineFormService.getPaymentLine).toHaveBeenCalled();
      expect(paymentLineService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IPaymentLine>();
      const paymentLine = { id: 14093 };
      vitest.spyOn(paymentLineService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paymentLine });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(paymentLineService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('comparePaymentBatch', () => {
      it('should forward to paymentBatchService', () => {
        const entity = { id: 14878 };
        const entity2 = { id: 28460 };
        vitest.spyOn(paymentBatchService, 'comparePaymentBatch');
        comp.comparePaymentBatch(entity, entity2);
        expect(paymentBatchService.comparePaymentBatch).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareGranthiSingh', () => {
      it('should forward to granthiSinghService', () => {
        const entity = { id: 5935 };
        const entity2 = { id: 21886 };
        vitest.spyOn(granthiSinghService, 'compareGranthiSingh');
        comp.compareGranthiSingh(entity, entity2);
        expect(granthiSinghService.compareGranthiSingh).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareRosterDuty', () => {
      it('should forward to rosterDutyService', () => {
        const entity = { id: 24420 };
        const entity2 = { id: 28477 };
        vitest.spyOn(rosterDutyService, 'compareRosterDuty');
        comp.compareRosterDuty(entity, entity2);
        expect(rosterDutyService.compareRosterDuty).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
