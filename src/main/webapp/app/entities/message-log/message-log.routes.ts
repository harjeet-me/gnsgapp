import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import MessageLogResolve from './route/message-log-routing-resolve.service';

const messageLogRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/message-log').then(m => m.MessageLog),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/message-log-detail').then(m => m.MessageLogDetail),
    resolve: {
      messageLog: MessageLogResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/message-log-update').then(m => m.MessageLogUpdate),
    resolve: {
      messageLog: MessageLogResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/message-log-update').then(m => m.MessageLogUpdate),
    resolve: {
      messageLog: MessageLogResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default messageLogRoute;
