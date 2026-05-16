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
import { DonationReceiptStatus } from 'app/entities/enumerations/donation-receipt-status.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';
import { IDonationReceipt } from '../donation-receipt.model';
import { DonationReceiptService } from '../service/donation-receipt.service';

import { DonationReceiptFormGroup, DonationReceiptFormService } from './donation-receipt-form.service';

@Component({
  selector: 'jhi-donation-receipt-update',
  templateUrl: './donation-receipt-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class DonationReceiptUpdate implements OnInit {
  readonly isSaving = signal(false);
  donationReceipt: IDonationReceipt | null = null;
  donationReceiptStatusValues = Object.keys(DonationReceiptStatus);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected donationReceiptService = inject(DonationReceiptService);
  protected donationReceiptFormService = inject(DonationReceiptFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DonationReceiptFormGroup = this.donationReceiptFormService.createDonationReceiptFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ donationReceipt }) => {
      this.donationReceipt = donationReceipt;
      if (donationReceipt) {
        this.updateForm(donationReceipt);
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
    const donationReceipt = this.donationReceiptFormService.getDonationReceipt(this.editForm);
    if (donationReceipt.id === null) {
      this.subscribeToSaveResponse(this.donationReceiptService.create(donationReceipt));
    } else {
      this.subscribeToSaveResponse(this.donationReceiptService.update(donationReceipt));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IDonationReceipt | null>): void {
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

  protected updateForm(donationReceipt: IDonationReceipt): void {
    this.donationReceipt = donationReceipt;
    this.donationReceiptFormService.resetForm(this.editForm, donationReceipt);
  }
}
