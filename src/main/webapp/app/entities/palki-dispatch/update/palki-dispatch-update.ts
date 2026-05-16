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
import { IBooking } from 'app/entities/booking/booking.model';
import { BookingService } from 'app/entities/booking/service/booking.service';
import { PalkiDispatchStatus } from 'app/entities/enumerations/palki-dispatch-status.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IPalkiDispatch } from '../palki-dispatch.model';
import { PalkiDispatchService } from '../service/palki-dispatch.service';

import { PalkiDispatchFormGroup, PalkiDispatchFormService } from './palki-dispatch-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';

@Component({
  selector: 'jhi-palki-dispatch-update',
  templateUrl: './palki-dispatch-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class PalkiDispatchUpdate implements OnInit {
  readonly isSaving = signal(false);
  palkiDispatch: IPalkiDispatch | null = null;
  palkiDispatchStatusValues = Object.keys(PalkiDispatchStatus);

  bookingsSharedCollection = signal<IBooking[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected palkiDispatchService = inject(PalkiDispatchService);
  protected palkiDispatchFormService = inject(PalkiDispatchFormService);
  protected bookingService = inject(BookingService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PalkiDispatchFormGroup = this.palkiDispatchFormService.createPalkiDispatchFormGroup();

  compareBooking = (o1: IBooking | null, o2: IBooking | null): boolean => this.bookingService.compareBooking(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ palkiDispatch }) => {
      this.palkiDispatch = palkiDispatch;
      if (palkiDispatch) {
        this.updateForm(palkiDispatch);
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
    const palkiDispatch = this.palkiDispatchFormService.getPalkiDispatch(this.editForm);
    if (palkiDispatch.id === null) {
      this.subscribeToSaveResponse(this.palkiDispatchService.create(palkiDispatch));
    } else {
      this.subscribeToSaveResponse(this.palkiDispatchService.update(palkiDispatch));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IPalkiDispatch | null>): void {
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

  protected updateForm(palkiDispatch: IPalkiDispatch): void {
    this.palkiDispatch = palkiDispatch;
    this.palkiDispatchFormService.resetForm(this.editForm, palkiDispatch);

    this.bookingsSharedCollection.update(bookings =>
      this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, palkiDispatch.booking),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.bookingService
      .query()
      .pipe(map((res: HttpResponse<IBooking[]>) => res.body ?? []))
      .pipe(
        map((bookings: IBooking[]) => this.bookingService.addBookingToCollectionIfMissing<IBooking>(bookings, this.palkiDispatch?.booking)),
      )
      .subscribe((bookings: IBooking[]) => this.bookingsSharedCollection.set(bookings));
  }
}
