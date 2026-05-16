import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import { IAnandKarajBooking } from '../anand-karaj-booking.model';
import { AnandKarajBookingService } from '../service/anand-karaj-booking.service';

const anandKarajBookingResolve = (route: ActivatedRouteSnapshot): Observable<null | IAnandKarajBooking> => {
  const id = route.params.id;
  if (id) {
    const router = inject(Router);
    const service = inject(AnandKarajBookingService);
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

export default anandKarajBookingResolve;
