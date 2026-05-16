import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import ProgramListReportResolve from './route/program-list-report-routing-resolve.service';

const programListReportRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/program-list-report').then(m => m.ProgramListReport),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/program-list-report-detail').then(m => m.ProgramListReportDetail),
    resolve: {
      programListReport: ProgramListReportResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/program-list-report-update').then(m => m.ProgramListReportUpdate),
    resolve: {
      programListReport: ProgramListReportResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/program-list-report-update').then(m => m.ProgramListReportUpdate),
    resolve: {
      programListReport: ProgramListReportResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default programListReportRoute;
