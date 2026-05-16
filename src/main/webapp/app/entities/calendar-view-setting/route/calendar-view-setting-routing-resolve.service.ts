import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { ICalendarViewSetting } from '../calendar-view-setting.model';
import { CalendarViewSettingService } from '../service/calendar-view-setting.service';

const calendarViewSettingResolve = (route: ActivatedRouteSnapshot): Observable<null | ICalendarViewSetting> => {
  const id = route.params.id;
  if (id) {
    const router = inject(Router);
    const service = inject(CalendarViewSettingService);
    return service.find(id).pipe(
      catchError((error: HttpErrorResponse) => {
        if (error.status === 404) {
          router.navigate(['404']);
        } else {
          router.navigate(['error']);
        }
        return EMPTY;
      }),
    );
  }

  return of(null);
};

export default calendarViewSettingResolve;
