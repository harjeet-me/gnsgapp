import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import AutomationJobLogResolve from './route/automation-job-log-routing-resolve.service';

const automationJobLogRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/automation-job-log').then(m => m.AutomationJobLog),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/automation-job-log-detail').then(m => m.AutomationJobLogDetail),
    resolve: {
      automationJobLog: AutomationJobLogResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/automation-job-log-update').then(m => m.AutomationJobLogUpdate),
    resolve: {
      automationJobLog: AutomationJobLogResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/automation-job-log-update').then(m => m.AutomationJobLogUpdate),
    resolve: {
      automationJobLog: AutomationJobLogResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default automationJobLogRoute;
