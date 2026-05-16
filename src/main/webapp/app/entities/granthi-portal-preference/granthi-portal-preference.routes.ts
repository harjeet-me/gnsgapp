import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import GranthiPortalPreferenceResolve from './route/granthi-portal-preference-routing-resolve.service';

const granthiPortalPreferenceRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/granthi-portal-preference').then(m => m.GranthiPortalPreference),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/granthi-portal-preference-detail').then(m => m.GranthiPortalPreferenceDetail),
    resolve: {
      granthiPortalPreference: GranthiPortalPreferenceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/granthi-portal-preference-update').then(m => m.GranthiPortalPreferenceUpdate),
    resolve: {
      granthiPortalPreference: GranthiPortalPreferenceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/granthi-portal-preference-update').then(m => m.GranthiPortalPreferenceUpdate),
    resolve: {
      granthiPortalPreference: GranthiPortalPreferenceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default granthiPortalPreferenceRoute;
