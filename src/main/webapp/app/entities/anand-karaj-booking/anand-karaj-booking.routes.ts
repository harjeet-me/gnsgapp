import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import AnandKarajBookingResolve from './route/anand-karaj-booking-routing-resolve.service';

const anandKarajBookingRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/anand-karaj-booking').then(m => m.AnandKarajBooking),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/anand-karaj-booking-detail').then(m => m.AnandKarajBookingDetail),
    resolve: {
      anandKarajBooking: AnandKarajBookingResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/anand-karaj-booking-update').then(m => m.AnandKarajBookingUpdate),
    resolve: {
      anandKarajBooking: AnandKarajBookingResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/anand-karaj-booking-update').then(m => m.AnandKarajBookingUpdate),
    resolve: {
      anandKarajBooking: AnandKarajBookingResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default anandKarajBookingRoute;
