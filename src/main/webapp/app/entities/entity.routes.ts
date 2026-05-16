import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'gnsgappApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'user-management',
    data: { pageTitle: 'userManagement.home.title' },
    loadChildren: () => import('./admin/user-management/user-management.routes'),
  },
  {
    path: 'granthi-singh',
    data: { pageTitle: 'gnsgappApp.granthiSingh.home.title' },
    loadChildren: () => import('./granthi-singh/granthi-singh.routes'),
  },
  {
    path: 'program-definition',
    data: { pageTitle: 'gnsgappApp.programDefinition.home.title' },
    loadChildren: () => import('./program-definition/program-definition.routes'),
  },
  {
    path: 'location',
    data: { pageTitle: 'gnsgappApp.location.home.title' },
    loadChildren: () => import('./location/location.routes'),
  },
  {
    path: 'booking',
    data: { pageTitle: 'gnsgappApp.booking.home.title' },
    loadChildren: () => import('./booking/booking.routes'),
  },
  {
    path: 'anand-karaj-booking',
    data: { pageTitle: 'gnsgappApp.anandKarajBooking.home.title' },
    loadChildren: () => import('./anand-karaj-booking/anand-karaj-booking.routes'),
  },
  {
    path: 'roster-duty',
    data: { pageTitle: 'gnsgappApp.rosterDuty.home.title' },
    loadChildren: () => import('./roster-duty/roster-duty.routes'),
  },
  {
    path: 'payment-batch',
    data: { pageTitle: 'gnsgappApp.paymentBatch.home.title' },
    loadChildren: () => import('./payment-batch/payment-batch.routes'),
  },
  {
    path: 'payment-line',
    data: { pageTitle: 'gnsgappApp.paymentLine.home.title' },
    loadChildren: () => import('./payment-line/payment-line.routes'),
  },
  {
    path: 'duty-attendance',
    data: { pageTitle: 'gnsgappApp.dutyAttendance.home.title' },
    loadChildren: () => import('./duty-attendance/duty-attendance.routes'),
  },
  {
    path: 'automation-job-log',
    data: { pageTitle: 'gnsgappApp.automationJobLog.home.title' },
    loadChildren: () => import('./automation-job-log/automation-job-log.routes'),
  },
  {
    path: 'report-snapshot',
    data: { pageTitle: 'gnsgappApp.reportSnapshot.home.title' },
    loadChildren: () => import('./report-snapshot/report-snapshot.routes'),
  },
  {
    path: 'program-list-report',
    data: { pageTitle: 'gnsgappApp.programListReport.home.title' },
    loadChildren: () => import('./program-list-report/program-list-report.routes'),
  },
  {
    path: 'audit-event',
    data: { pageTitle: 'gnsgappApp.auditEvent.home.title' },
    loadChildren: () => import('./audit-event/audit-event.routes'),
  },
  {
    path: 'granthi-portal-preference',
    data: { pageTitle: 'gnsgappApp.granthiPortalPreference.home.title' },
    loadChildren: () => import('./granthi-portal-preference/granthi-portal-preference.routes'),
  },
  {
    path: 'donation-receipt',
    data: { pageTitle: 'gnsgappApp.donationReceipt.home.title' },
    loadChildren: () => import('./donation-receipt/donation-receipt.routes'),
  },
  {
    path: 'recurring-program',
    data: { pageTitle: 'gnsgappApp.recurringProgram.home.title' },
    loadChildren: () => import('./recurring-program/recurring-program.routes'),
  },
  {
    path: 'volunteer-duty',
    data: { pageTitle: 'gnsgappApp.volunteerDuty.home.title' },
    loadChildren: () => import('./volunteer-duty/volunteer-duty.routes'),
  },
  {
    path: 'notification-template',
    data: { pageTitle: 'gnsgappApp.notificationTemplate.home.title' },
    loadChildren: () => import('./notification-template/notification-template.routes'),
  },
  {
    path: 'task-checklist',
    data: { pageTitle: 'gnsgappApp.taskChecklist.home.title' },
    loadChildren: () => import('./task-checklist/task-checklist.routes'),
  },
  {
    path: 'media-archive',
    data: { pageTitle: 'gnsgappApp.mediaArchive.home.title' },
    loadChildren: () => import('./media-archive/media-archive.routes'),
  },
  {
    path: 'palki-dispatch',
    data: { pageTitle: 'gnsgappApp.palkiDispatch.home.title' },
    loadChildren: () => import('./palki-dispatch/palki-dispatch.routes'),
  },
  {
    path: 'announcement',
    data: { pageTitle: 'gnsgappApp.announcement.home.title' },
    loadChildren: () => import('./announcement/announcement.routes'),
  },
  {
    path: 'attachment',
    data: { pageTitle: 'gnsgappApp.attachment.home.title' },
    loadChildren: () => import('./attachment/attachment.routes'),
  },
  {
    path: 'activity-log',
    data: { pageTitle: 'gnsgappApp.activityLog.home.title' },
    loadChildren: () => import('./activity-log/activity-log.routes'),
  },
  {
    path: 'message-log',
    data: { pageTitle: 'gnsgappApp.messageLog.home.title' },
    loadChildren: () => import('./message-log/message-log.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
