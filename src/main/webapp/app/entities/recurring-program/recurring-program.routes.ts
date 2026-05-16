import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import RecurringProgramResolve from './route/recurring-program-routing-resolve.service';

const recurringProgramRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/recurring-program').then(m => m.RecurringProgram),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/recurring-program-detail').then(m => m.RecurringProgramDetail),
    resolve: {
      recurringProgram: RecurringProgramResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/recurring-program-update').then(m => m.RecurringProgramUpdate),
    resolve: {
      recurringProgram: RecurringProgramResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/recurring-program-update').then(m => m.RecurringProgramUpdate),
    resolve: {
      recurringProgram: RecurringProgramResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default recurringProgramRoute;
