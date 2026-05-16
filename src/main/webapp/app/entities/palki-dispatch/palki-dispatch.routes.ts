import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import PalkiDispatchResolve from './route/palki-dispatch-routing-resolve.service';

const palkiDispatchRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/palki-dispatch').then(m => m.PalkiDispatch),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/palki-dispatch-detail').then(m => m.PalkiDispatchDetail),
    resolve: {
      palkiDispatch: PalkiDispatchResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/palki-dispatch-update').then(m => m.PalkiDispatchUpdate),
    resolve: {
      palkiDispatch: PalkiDispatchResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/palki-dispatch-update').then(m => m.PalkiDispatchUpdate),
    resolve: {
      palkiDispatch: PalkiDispatchResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default palkiDispatchRoute;
