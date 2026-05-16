import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import CalendarViewSettingResolve from './route/calendar-view-setting-routing-resolve.service';

const calendarViewSettingRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/calendar-view-setting').then(m => m.CalendarViewSetting),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/calendar-view-setting-detail').then(m => m.CalendarViewSettingDetail),
    resolve: {
      calendarViewSetting: CalendarViewSettingResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/calendar-view-setting-update').then(m => m.CalendarViewSettingUpdate),
    resolve: {
      calendarViewSetting: CalendarViewSettingResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/calendar-view-setting-update').then(m => m.CalendarViewSettingUpdate),
    resolve: {
      calendarViewSetting: CalendarViewSettingResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default calendarViewSettingRoute;
