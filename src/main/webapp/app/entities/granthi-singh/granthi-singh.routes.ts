import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import GranthiSinghResolve from './route/granthi-singh-routing-resolve.service';

const granthiSinghRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/granthi-singh').then(m => m.GranthiSingh),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/granthi-singh-detail').then(m => m.GranthiSinghDetail),
    resolve: {
      granthiSingh: GranthiSinghResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/granthi-singh-update').then(m => m.GranthiSinghUpdate),
    resolve: {
      granthiSingh: GranthiSinghResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/granthi-singh-update').then(m => m.GranthiSinghUpdate),
    resolve: {
      granthiSingh: GranthiSinghResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default granthiSinghRoute;
