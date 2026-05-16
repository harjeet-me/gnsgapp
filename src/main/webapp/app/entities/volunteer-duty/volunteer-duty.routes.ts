import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import VolunteerDutyResolve from './route/volunteer-duty-routing-resolve.service';

const volunteerDutyRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/volunteer-duty').then(m => m.VolunteerDuty),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/volunteer-duty-detail').then(m => m.VolunteerDutyDetail),
    resolve: {
      volunteerDuty: VolunteerDutyResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/volunteer-duty-update').then(m => m.VolunteerDutyUpdate),
    resolve: {
      volunteerDuty: VolunteerDutyResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/volunteer-duty-update').then(m => m.VolunteerDutyUpdate),
    resolve: {
      volunteerDuty: VolunteerDutyResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default volunteerDutyRoute;
