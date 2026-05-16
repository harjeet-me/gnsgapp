import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import DutyAttendanceResolve from './route/duty-attendance-routing-resolve.service';

const dutyAttendanceRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/duty-attendance').then(m => m.DutyAttendance),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/duty-attendance-detail').then(m => m.DutyAttendanceDetail),
    resolve: {
      dutyAttendance: DutyAttendanceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/duty-attendance-update').then(m => m.DutyAttendanceUpdate),
    resolve: {
      dutyAttendance: DutyAttendanceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/duty-attendance-update').then(m => m.DutyAttendanceUpdate),
    resolve: {
      dutyAttendance: DutyAttendanceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default dutyAttendanceRoute;
