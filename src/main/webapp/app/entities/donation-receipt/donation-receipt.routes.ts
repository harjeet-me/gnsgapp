import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import DonationReceiptResolve from './route/donation-receipt-routing-resolve.service';

const donationReceiptRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/donation-receipt').then(m => m.DonationReceipt),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/donation-receipt-detail').then(m => m.DonationReceiptDetail),
    resolve: {
      donationReceipt: DonationReceiptResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/donation-receipt-update').then(m => m.DonationReceiptUpdate),
    resolve: {
      donationReceipt: DonationReceiptResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/donation-receipt-update').then(m => m.DonationReceiptUpdate),
    resolve: {
      donationReceipt: DonationReceiptResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default donationReceiptRoute;
