import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import TaskChecklistResolve from './route/task-checklist-routing-resolve.service';

const taskChecklistRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/task-checklist').then(m => m.TaskChecklist),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/task-checklist-detail').then(m => m.TaskChecklistDetail),
    resolve: {
      taskChecklist: TaskChecklistResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/task-checklist-update').then(m => m.TaskChecklistUpdate),
    resolve: {
      taskChecklist: TaskChecklistResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/task-checklist-update').then(m => m.TaskChecklistUpdate),
    resolve: {
      taskChecklist: TaskChecklistResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default taskChecklistRoute;
