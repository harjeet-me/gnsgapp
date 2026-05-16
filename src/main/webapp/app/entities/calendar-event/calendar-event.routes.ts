import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import CalendarEventResolve from './route/calendar-event-routing-resolve.service';

const calendarEventRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/calendar-event').then(m => m.CalendarEvent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/calendar-event-detail').then(m => m.CalendarEventDetail),
    resolve: {
      calendarEvent: CalendarEventResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/calendar-event-update').then(m => m.CalendarEventUpdate),
    resolve: {
      calendarEvent: CalendarEventResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/calendar-event-update').then(m => m.CalendarEventUpdate),
    resolve: {
      calendarEvent: CalendarEventResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default calendarEventRoute;
