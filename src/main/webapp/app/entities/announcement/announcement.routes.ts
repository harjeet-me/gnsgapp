import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import AnnouncementResolve from './route/announcement-routing-resolve.service';

const announcementRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/announcement').then(m => m.Announcement),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/announcement-detail').then(m => m.AnnouncementDetail),
    resolve: {
      announcement: AnnouncementResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/announcement-update').then(m => m.AnnouncementUpdate),
    resolve: {
      announcement: AnnouncementResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/announcement-update').then(m => m.AnnouncementUpdate),
    resolve: {
      announcement: AnnouncementResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default announcementRoute;
