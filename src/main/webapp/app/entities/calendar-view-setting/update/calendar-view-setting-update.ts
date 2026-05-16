import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { CalendarViewType } from 'app/entities/enumerations/calendar-view-type.model';
import { AlertError } from 'app/shared/alert/alert-error';
import { TranslateDirective } from 'app/shared/language';
import { ICalendarViewSetting } from '../calendar-view-setting.model';
import { CalendarViewSettingService } from '../service/calendar-view-setting.service';

import { CalendarViewSettingFormGroup, CalendarViewSettingFormService } from './calendar-view-setting-form.service';

@Component({
  selector: 'jhi-calendar-view-setting-update',
  templateUrl: './calendar-view-setting-update.html',
  imports: [TranslateDirective, TranslateModule, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class CalendarViewSettingUpdate implements OnInit {
  readonly isSaving = signal(false);
  calendarViewSetting: ICalendarViewSetting | null = null;
  calendarViewTypeValues = Object.keys(CalendarViewType);

  protected calendarViewSettingService = inject(CalendarViewSettingService);
  protected calendarViewSettingFormService = inject(CalendarViewSettingFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CalendarViewSettingFormGroup = this.calendarViewSettingFormService.createCalendarViewSettingFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ calendarViewSetting }) => {
      this.calendarViewSetting = calendarViewSetting;
      if (calendarViewSetting) {
        this.updateForm(calendarViewSetting);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const calendarViewSetting = this.calendarViewSettingFormService.getCalendarViewSetting(this.editForm);
    if (calendarViewSetting.id === null) {
      this.subscribeToSaveResponse(this.calendarViewSettingService.create(calendarViewSetting));
    } else {
      this.subscribeToSaveResponse(this.calendarViewSettingService.update(calendarViewSetting));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ICalendarViewSetting | null>): void {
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

  protected updateForm(calendarViewSetting: ICalendarViewSetting): void {
    this.calendarViewSetting = calendarViewSetting;
    this.calendarViewSettingFormService.resetForm(this.editForm, calendarViewSetting);
  }
}
