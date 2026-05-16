import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { IProgramListReport } from '../program-list-report.model';
import { ProgramListReportService } from '../service/program-list-report.service';

const programListReportResolve = (route: ActivatedRouteSnapshot): Observable<null | IProgramListReport> => {
  const id = route.params.id;
  if (id) {
    const router = inject(Router);
    const service = inject(ProgramListReportService);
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

export default programListReportResolve;
