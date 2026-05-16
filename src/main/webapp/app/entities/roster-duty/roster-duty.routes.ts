import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import RosterDutyResolve from './route/roster-duty-routing-resolve.service';

const rosterDutyRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/roster-duty').then(m => m.RosterDuty),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/roster-duty-detail').then(m => m.RosterDutyDetail),
    resolve: {
      rosterDuty: RosterDutyResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/roster-duty-update').then(m => m.RosterDutyUpdate),
    resolve: {
      rosterDuty: RosterDutyResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/roster-duty-update').then(m => m.RosterDutyUpdate),
    resolve: {
      rosterDuty: RosterDutyResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default rosterDutyRoute;
