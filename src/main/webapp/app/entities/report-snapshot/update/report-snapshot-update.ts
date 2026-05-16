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
import { ExportFormat } from 'app/entities/enumerations/export-format.model';
import { ReportType } from 'app/entities/enumerations/report-type.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { AlertErrorModel } from 'app/shared/alert/alert-error.model';
import { TranslateDirective } from 'app/shared/language';

import { IReportSnapshot } from '../report-snapshot.model';
import { ReportSnapshotService } from '../service/report-snapshot.service';

import { ReportSnapshotFormGroup, ReportSnapshotFormService } from './report-snapshot-form.service';

@Component({
  selector: 'jhi-report-snapshot-update',
  templateUrl: './report-snapshot-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class ReportSnapshotUpdate implements OnInit {
  readonly isSaving = signal(false);
  reportSnapshot: IReportSnapshot | null = null;
  reportTypeValues = Object.keys(ReportType);
  exportFormatValues = Object.keys(ExportFormat);

  protected dataUtils = inject(DataUtils);
  protected eventManager = inject(EventManager);
  protected reportSnapshotService = inject(ReportSnapshotService);
  protected reportSnapshotFormService = inject(ReportSnapshotFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ReportSnapshotFormGroup = this.reportSnapshotFormService.createReportSnapshotFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ reportSnapshot }) => {
      this.reportSnapshot = reportSnapshot;
      if (reportSnapshot) {
        this.updateForm(reportSnapshot);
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
    const reportSnapshot = this.reportSnapshotFormService.getReportSnapshot(this.editForm);
    if (reportSnapshot.id === null) {
      this.subscribeToSaveResponse(this.reportSnapshotService.create(reportSnapshot));
    } else {
      this.subscribeToSaveResponse(this.reportSnapshotService.update(reportSnapshot));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IReportSnapshot | null>): void {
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

  protected updateForm(reportSnapshot: IReportSnapshot): void {
    this.reportSnapshot = reportSnapshot;
    this.reportSnapshotFormService.resetForm(this.editForm, reportSnapshot);
  }
}
