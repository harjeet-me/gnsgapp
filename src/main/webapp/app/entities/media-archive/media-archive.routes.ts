import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import MediaArchiveResolve from './route/media-archive-routing-resolve.service';

const mediaArchiveRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/media-archive').then(m => m.MediaArchive),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/media-archive-detail').then(m => m.MediaArchiveDetail),
    resolve: {
      mediaArchive: MediaArchiveResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/media-archive-update').then(m => m.MediaArchiveUpdate),
    resolve: {
      mediaArchive: MediaArchiveResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/media-archive-update').then(m => m.MediaArchiveUpdate),
    resolve: {
      mediaArchive: MediaArchiveResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default mediaArchiveRoute;
