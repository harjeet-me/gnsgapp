import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import AuditEventResolve from './route/audit-event-routing-resolve.service';

const auditEventRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/audit-event').then(m => m.AuditEvent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/audit-event-detail').then(m => m.AuditEventDetail),
    resolve: {
      auditEvent: AuditEventResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/audit-event-update').then(m => m.AuditEventUpdate),
    resolve: {
      auditEvent: AuditEventResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/audit-event-update').then(m => m.AuditEventUpdate),
    resolve: {
      auditEvent: AuditEventResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default auditEventRoute;
