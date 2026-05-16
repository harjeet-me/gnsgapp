import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbInputDatepicker } from '@ng-bootstrap/ng-bootstrap/datepicker';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { PaymentLineType } from 'app/entities/enumerations/payment-line-type.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { IPaymentBatch } from 'app/entities/payment-batch/payment-batch.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IPaymentLine } from '../payment-line.model';
import { PaymentLineService } from '../service/payment-line.service';

import { PaymentLineFormGroup, PaymentLineFormService } from './payment-line-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { PaymentBatchService } from 'app/entities/payment-batch/service/payment-batch.service';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';
import { RosterDutyService } from 'app/entities/roster-duty/service/roster-duty.service';

@Component({
  selector: 'jhi-payment-line-update',
  templateUrl: './payment-line-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class PaymentLineUpdate implements OnInit {
  readonly isSaving = signal(false);
  paymentLine: IPaymentLine | null = null;
  paymentLineTypeValues = Object.keys(PaymentLineType);

  paymentBatchesSharedCollection = signal<IPaymentBatch[]>([]);
  granthiSinghsSharedCollection = signal<IGranthiSingh[]>([]);
  rosterDutiesSharedCollection = signal<IRosterDuty[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected paymentLineService = inject(PaymentLineService);
  protected paymentLineFormService = inject(PaymentLineFormService);
  protected paymentBatchService = inject(PaymentBatchService);
  protected granthiSinghService = inject(GranthiSinghService);
  protected rosterDutyService = inject(RosterDutyService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PaymentLineFormGroup = this.paymentLineFormService.createPaymentLineFormGroup();

  comparePaymentBatch = (o1: IPaymentBatch | null, o2: IPaymentBatch | null): boolean =>
    this.paymentBatchService.comparePaymentBatch(o1, o2);

  compareGranthiSingh = (o1: IGranthiSingh | null, o2: IGranthiSingh | null): boolean =>
    this.granthiSinghService.compareGranthiSingh(o1, o2);

  compareRosterDuty = (o1: IRosterDuty | null, o2: IRosterDuty | null): boolean => this.rosterDutyService.compareRosterDuty(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ paymentLine }) => {
      this.paymentLine = paymentLine;
      if (paymentLine) {
        this.updateForm(paymentLine);
      }

      this.loadRelationshipsOptions();
    });
  }

  byteSize(base64String: string): string {
    return this.dataUtils.byteSize(base64String);
  }

  openFile(base64String: string, contentType: string | null | undefined): void {
    this.dataUtils.openFile(base64String, contentType);
  }

  setFileData(event: Event, field: string, isImage: boolean): void {
    this.dataUtils.loadFileToForm(event, this.editForm, field, isImage).subscribe({
      error: (err: FileLoadError) =>
        this.eventManager.broadcast(new EventWithContent<AlertErrorModel>('gnsgappApp.error', { ...err, key: `error.file.${err.key}` })),
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const paymentLine = this.paymentLineFormService.getPaymentLine(this.editForm);
    if (paymentLine.id === null) {
      this.subscribeToSaveResponse(this.paymentLineService.create(paymentLine));
    } else {
      this.subscribeToSaveResponse(this.paymentLineService.update(paymentLine));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IPaymentLine | null>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving.set(false);
  }

  protected updateForm(paymentLine: IPaymentLine): void {
    this.paymentLine = paymentLine;
    this.paymentLineFormService.resetForm(this.editForm, paymentLine);

    this.paymentBatchesSharedCollection.update(paymentBatches =>
      this.paymentBatchService.addPaymentBatchToCollectionIfMissing<IPaymentBatch>(paymentBatches, paymentLine.paymentBatch),
    );
    this.granthiSinghsSharedCollection.update(granthiSinghs =>
      this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, paymentLine.granthi),
    );
    this.rosterDutiesSharedCollection.update(rosterDuties =>
      this.rosterDutyService.addRosterDutyToCollectionIfMissing<IRosterDuty>(rosterDuties, paymentLine.rosterDuty),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.paymentBatchService
      .query()
      .pipe(map((res: HttpResponse<IPaymentBatch[]>) => res.body ?? []))
      .pipe(
        map((paymentBatches: IPaymentBatch[]) =>
          this.paymentBatchService.addPaymentBatchToCollectionIfMissing<IPaymentBatch>(paymentBatches, this.paymentLine?.paymentBatch),
        ),
      )
      .subscribe((paymentBatches: IPaymentBatch[]) => this.paymentBatchesSharedCollection.set(paymentBatches));

    this.granthiSinghService
      .query()
      .pipe(map((res: HttpResponse<IGranthiSingh[]>) => res.body ?? []))
      .pipe(
        map((granthiSinghs: IGranthiSingh[]) =>
          this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, this.paymentLine?.granthi),
        ),
      )
      .subscribe((granthiSinghs: IGranthiSingh[]) => this.granthiSinghsSharedCollection.set(granthiSinghs));

    this.rosterDutyService
      .query()
      .pipe(map((res: HttpResponse<IRosterDuty[]>) => res.body ?? []))
      .pipe(
        map((rosterDuties: IRosterDuty[]) =>
          this.rosterDutyService.addRosterDutyToCollectionIfMissing<IRosterDuty>(rosterDuties, this.paymentLine?.rosterDuty),
        ),
      )
      .subscribe((rosterDuties: IRosterDuty[]) => this.rosterDutiesSharedCollection.set(rosterDuties));
  }
}
