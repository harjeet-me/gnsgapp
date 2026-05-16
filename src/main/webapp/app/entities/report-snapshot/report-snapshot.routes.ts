import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import ReportSnapshotResolve from './route/report-snapshot-routing-resolve.service';

const reportSnapshotRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/report-snapshot').then(m => m.ReportSnapshot),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/report-snapshot-detail').then(m => m.ReportSnapshotDetail),
    resolve: {
      reportSnapshot: ReportSnapshotResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/report-snapshot-update').then(m => m.ReportSnapshotUpdate),
    resolve: {
      reportSnapshot: ReportSnapshotResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/report-snapshot-update').then(m => m.ReportSnapshotUpdate),
    resolve: {
      reportSnapshot: ReportSnapshotResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default reportSnapshotRoute;
