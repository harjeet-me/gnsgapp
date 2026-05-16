import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbInputDatepicker } from '@ng-bootstrap/ng-bootstrap/datepicker';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { DataUtils, FileLoadError } from 'app/core/util/data-util.service';
import { EventManager, EventWithContent } from 'app/core/util/event-manager.service';
import { PaymentStatus } from 'app/entities/enumerations/payment-status.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IPaymentBatch } from '../payment-batch.model';
import { PaymentBatchService } from '../service/payment-batch.service';

import { PaymentBatchFormGroup, PaymentBatchFormService } from './payment-batch-form.service';

@Component({
  selector: 'jhi-payment-batch-update',
  templateUrl: './payment-batch-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class PaymentBatchUpdate implements OnInit {
  readonly isSaving = signal(false);
  paymentBatch: IPaymentBatch | null = null;
  paymentStatusValues = Object.keys(PaymentStatus);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected paymentBatchService = inject(PaymentBatchService);
  protected paymentBatchFormService = inject(PaymentBatchFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PaymentBatchFormGroup = this.paymentBatchFormService.createPaymentBatchFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ paymentBatch }) => {
      this.paymentBatch = paymentBatch;
      if (paymentBatch) {
        this.updateForm(paymentBatch);
      }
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
    const paymentBatch = this.paymentBatchFormService.getPaymentBatch(this.editForm);
    if (paymentBatch.id === null) {
      this.subscribeToSaveResponse(this.paymentBatchService.create(paymentBatch));
    } else {
      this.subscribeToSaveResponse(this.paymentBatchService.update(paymentBatch));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IPaymentBatch | null>): void {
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

  protected updateForm(paymentBatch: IPaymentBatch): void {
    this.paymentBatch = paymentBatch;
    this.paymentBatchFormService.resetForm(this.editForm, paymentBatch);
  }
}
