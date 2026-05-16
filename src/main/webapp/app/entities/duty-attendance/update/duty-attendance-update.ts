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
import { AttendanceStatus } from 'app/entities/enumerations/attendance-status.model';
import { IGranthiSingh } from 'app/entities/granthi-singh/granthi-singh.model';
import { IRosterDuty } from 'app/entities/roster-duty/roster-duty.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';

import { IDutyAttendance } from '../duty-attendance.model';
import { DutyAttendanceService } from '../service/duty-attendance.service';

import { DutyAttendanceFormGroup, DutyAttendanceFormService } from './duty-attendance-form.service';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { RosterDutyService } from 'app/entities/roster-duty/service/roster-duty.service';
import { GranthiSinghService } from 'app/entities/granthi-singh/service/granthi-singh.service';

@Component({
  selector: 'jhi-duty-attendance-update',
  templateUrl: './duty-attendance-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class DutyAttendanceUpdate implements OnInit {
  readonly isSaving = signal(false);
  dutyAttendance: IDutyAttendance | null = null;
  attendanceStatusValues = Object.keys(AttendanceStatus);

  rosterDutiesSharedCollection = signal<IRosterDuty[]>([]);
  granthiSinghsSharedCollection = signal<IGranthiSingh[]>([]);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected dutyAttendanceService = inject(DutyAttendanceService);
  protected dutyAttendanceFormService = inject(DutyAttendanceFormService);
  protected rosterDutyService = inject(RosterDutyService);
  protected granthiSinghService = inject(GranthiSinghService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DutyAttendanceFormGroup = this.dutyAttendanceFormService.createDutyAttendanceFormGroup();

  compareRosterDuty = (o1: IRosterDuty | null, o2: IRosterDuty | null): boolean => this.rosterDutyService.compareRosterDuty(o1, o2);

  compareGranthiSingh = (o1: IGranthiSingh | null, o2: IGranthiSingh | null): boolean =>
    this.granthiSinghService.compareGranthiSingh(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ dutyAttendance }) => {
      this.dutyAttendance = dutyAttendance;
      if (dutyAttendance) {
        this.updateForm(dutyAttendance);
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
    const dutyAttendance = this.dutyAttendanceFormService.getDutyAttendance(this.editForm);
    if (dutyAttendance.id === null) {
      this.subscribeToSaveResponse(this.dutyAttendanceService.create(dutyAttendance));
    } else {
      this.subscribeToSaveResponse(this.dutyAttendanceService.update(dutyAttendance));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IDutyAttendance | null>): void {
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

  protected updateForm(dutyAttendance: IDutyAttendance): void {
    this.dutyAttendance = dutyAttendance;
    this.dutyAttendanceFormService.resetForm(this.editForm, dutyAttendance);

    this.rosterDutiesSharedCollection.update(rosterDuties =>
      this.rosterDutyService.addRosterDutyToCollectionIfMissing<IRosterDuty>(rosterDuties, dutyAttendance.rosterDuty),
    );
    this.granthiSinghsSharedCollection.update(granthiSinghs =>
      this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, dutyAttendance.granthi),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.rosterDutyService
      .query()
      .pipe(map((res: HttpResponse<IRosterDuty[]>) => res.body ?? []))
      .pipe(
        map((rosterDuties: IRosterDuty[]) =>
          this.rosterDutyService.addRosterDutyToCollectionIfMissing<IRosterDuty>(rosterDuties, this.dutyAttendance?.rosterDuty),
        ),
      )
      .subscribe((rosterDuties: IRosterDuty[]) => this.rosterDutiesSharedCollection.set(rosterDuties));

    this.granthiSinghService
      .query()
      .pipe(map((res: HttpResponse<IGranthiSingh[]>) => res.body ?? []))
      .pipe(
        map((granthiSinghs: IGranthiSingh[]) =>
          this.granthiSinghService.addGranthiSinghToCollectionIfMissing<IGranthiSingh>(granthiSinghs, this.dutyAttendance?.granthi),
        ),
      )
      .subscribe((granthiSinghs: IGranthiSingh[]) => this.granthiSinghsSharedCollection.set(granthiSinghs));
  }
}
