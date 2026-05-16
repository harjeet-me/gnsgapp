import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslateModule } from '@ngx-translate/core';

import { Alert } from 'app/shared/alert/alert';
import { AlertError } from 'app/shared/alert/alert-error';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { ICalendarViewSetting } from '../calendar-view-setting.model';

@Component({
  selector: 'jhi-calendar-view-setting-detail',
  templateUrl: './calendar-view-setting-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, TranslateModule, RouterLink, FormatMediumDatetimePipe],
})
export class CalendarViewSettingDetail {
  readonly calendarViewSetting = input<ICalendarViewSetting | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
