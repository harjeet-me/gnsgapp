import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import ProgramDefinitionResolve from './route/program-definition-routing-resolve.service';

const programDefinitionRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/program-definition').then(m => m.ProgramDefinition),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/program-definition-detail').then(m => m.ProgramDefinitionDetail),
    resolve: {
      programDefinition: ProgramDefinitionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/program-definition-update').then(m => m.ProgramDefinitionUpdate),
    resolve: {
      programDefinition: ProgramDefinitionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/program-definition-update').then(m => m.ProgramDefinitionUpdate),
    resolve: {
      programDefinition: ProgramDefinitionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default programDefinitionRoute;
