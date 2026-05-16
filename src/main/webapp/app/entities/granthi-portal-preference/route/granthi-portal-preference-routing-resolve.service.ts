import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { IGranthiPortalPreference } from '../granthi-portal-preference.model';
import { GranthiPortalPreferenceService } from '../service/granthi-portal-preference.service';

const granthiPortalPreferenceResolve = (route: ActivatedRouteSnapshot): Observable<null | IGranthiPortalPreference> => {
  const id = route.params.id;
  if (id) {
    const router = inject(Router);
    const service = inject(GranthiPortalPreferenceService);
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

export default granthiPortalPreferenceResolve;
