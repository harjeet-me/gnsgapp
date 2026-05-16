import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDonationReceipt } from '../donation-receipt.model';
import { DonationReceiptService } from '../service/donation-receipt.service';

import { DonationReceiptFormService } from './donation-receipt-form.service';
import { DonationReceiptUpdate } from './donation-receipt-update';

describe('DonationReceipt Management Update Component', () => {
  let comp: DonationReceiptUpdate;
  let fixture: ComponentFixture<DonationReceiptUpdate>;
  let activatedRoute: ActivatedRoute;
  let donationReceiptFormService: DonationReceiptFormService;
  let donationReceiptService: DonationReceiptService;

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

    fixture = TestBed.createComponent(DonationReceiptUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    donationReceiptFormService = TestBed.inject(DonationReceiptFormService);
    donationReceiptService = TestBed.inject(DonationReceiptService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const donationReceipt: IDonationReceipt = { id: 9014 };

      activatedRoute.data = of({ donationReceipt });
      comp.ngOnInit();

      expect(comp.donationReceipt).toEqual(donationReceipt);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IDonationReceipt>();
      const donationReceipt = { id: 7768 };
      vitest.spyOn(donationReceiptFormService, 'getDonationReceipt').mockReturnValue(donationReceipt);
      vitest.spyOn(donationReceiptService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ donationReceipt });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(donationReceipt);
      saveSubject.complete();

      // THEN
      expect(donationReceiptFormService.getDonationReceipt).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(donationReceiptService.update).toHaveBeenCalledWith(expect.objectContaining(donationReceipt));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IDonationReceipt>();
      const donationReceipt = { id: 7768 };
      vitest.spyOn(donationReceiptFormService, 'getDonationReceipt').mockReturnValue({ id: null });
      vitest.spyOn(donationReceiptService, 'create').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ donationReceipt: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(donationReceipt);
      saveSubject.complete();

      // THEN
      expect(donationReceiptFormService.getDonationReceipt).toHaveBeenCalled();
      expect(donationReceiptService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IDonationReceipt>();
      const donationReceipt = { id: 7768 };
      vitest.spyOn(donationReceiptService, 'update').mockReturnValue(saveSubject);
      vitest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ donationReceipt });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(donationReceiptService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
