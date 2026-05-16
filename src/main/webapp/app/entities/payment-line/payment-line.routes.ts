import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import PaymentLineResolve from './route/payment-line-routing-resolve.service';

const paymentLineRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/payment-line').then(m => m.PaymentLine),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/payment-line-detail').then(m => m.PaymentLineDetail),
    resolve: {
      paymentLine: PaymentLineResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/payment-line-update').then(m => m.PaymentLineUpdate),
    resolve: {
      paymentLine: PaymentLineResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/payment-line-update').then(m => m.PaymentLineUpdate),
    resolve: {
      paymentLine: PaymentLineResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default paymentLineRoute;
