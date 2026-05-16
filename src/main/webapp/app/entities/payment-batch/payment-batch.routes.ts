import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import PaymentBatchResolve from './route/payment-batch-routing-resolve.service';

const paymentBatchRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/payment-batch').then(m => m.PaymentBatch),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/payment-batch-detail').then(m => m.PaymentBatchDetail),
    resolve: {
      paymentBatch: PaymentBatchResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/payment-batch-update').then(m => m.PaymentBatchUpdate),
    resolve: {
      paymentBatch: PaymentBatchResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/payment-batch-update').then(m => m.PaymentBatchUpdate),
    resolve: {
      paymentBatch: PaymentBatchResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default paymentBatchRoute;
