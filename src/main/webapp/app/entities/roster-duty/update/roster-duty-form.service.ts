import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IRosterDuty, NewRosterDuty } from '../roster-duty.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRosterDuty for edit and NewRosterDutyFormGroupInput for create.
 */
type RosterDutyFormGroupInput = IRosterDuty | PartialWithRequiredKeyOf<NewRosterDuty>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRosterDuty | NewRosterDuty> = Omit<
  T,
  'startTime' | 'endTime' | 'assignedAt' | 'respondedAt' | 'createdDate' | 'lastModifiedDate'
> & {
  startTime?: string | null;
  endTime?: string | null;
  assignedAt?: string | null;
  respondedAt?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

type RosterDutyFormRawValue = FormValueOf<IRosterDuty>;

type NewRosterDutyFormRawValue = FormValueOf<NewRosterDuty>;

type RosterDutyFormDefaults = Pick<
  NewRosterDuty,
  | 'id'
  | 'startTime'
  | 'endTime'
  | 'assignedAt'
  | 'respondedAt'
  | 'paymentEligible'
  | 'paymentGenerated'
  | 'createdDate'
  | 'lastModifiedDate'
  | 'archived'
>;

type RosterDutyFormGroupContent = {
  id: FormControl<RosterDutyFormRawValue['id'] | NewRosterDuty['id']>;
  dutyDate: FormControl<RosterDutyFormRawValue['dutyDate']>;
  startTime: FormControl<RosterDutyFormRawValue['startTime']>;
  endTime: FormControl<RosterDutyFormRawValue['endTime']>;
  dutyName: FormControl<RosterDutyFormRawValue['dutyName']>;
  dutyCategory: FormControl<RosterDutyFormRawValue['dutyCategory']>;
  locationText: FormControl<RosterDutyFormRawValue['locationText']>;
  status: FormControl<RosterDutyFormRawValue['status']>;
  attendanceStatus: FormControl<RosterDutyFormRawValue['attendanceStatus']>;
  assignedAt: FormControl<RosterDutyFormRawValue['assignedAt']>;
  respondedAt: FormControl<RosterDutyFormRawValue['respondedAt']>;
  declineReason: FormControl<RosterDutyFormRawValue['declineReason']>;
  rateAmount: FormControl<RosterDutyFormRawValue['rateAmount']>;
  calculatedAmount: FormControl<RosterDutyFormRawValue['calculatedAmount']>;
  paymentEligible: FormControl<RosterDutyFormRawValue['paymentEligible']>;
  paymentGenerated: FormControl<RosterDutyFormRawValue['paymentGenerated']>;
  notes: FormControl<RosterDutyFormRawValue['notes']>;
  completionNotes: FormControl<RosterDutyFormRawValue['completionNotes']>;
  extraData: FormControl<RosterDutyFormRawValue['extraData']>;
  createdDate: FormControl<RosterDutyFormRawValue['createdDate']>;
  createdBy: FormControl<RosterDutyFormRawValue['createdBy']>;
  lastModifiedDate: FormControl<RosterDutyFormRawValue['lastModifiedDate']>;
  lastModifiedBy: FormControl<RosterDutyFormRawValue['lastModifiedBy']>;
  archived: FormControl<RosterDutyFormRawValue['archived']>;
  assignedGranthi: FormControl<RosterDutyFormRawValue['assignedGranthi']>;
  booking: FormControl<RosterDutyFormRawValue['booking']>;
  anandKarajBooking: FormControl<RosterDutyFormRawValue['anandKarajBooking']>;
};

export type RosterDutyFormGroup = FormGroup<RosterDutyFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RosterDutyFormService {
  createRosterDutyFormGroup(rosterDuty?: RosterDutyFormGroupInput): RosterDutyFormGroup {
    const rosterDutyRawValue = this.convertRosterDutyToRosterDutyRawValue({
      ...this.getFormDefaults(),
      ...(rosterDuty ?? { id: null }),
    });
    return new FormGroup<RosterDutyFormGroupContent>({
      id: new FormControl(
        { value: rosterDutyRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      dutyDate: new FormControl(rosterDutyRawValue.dutyDate, {
        validators: [Validators.required],
      }),
      startTime: new FormControl(rosterDutyRawValue.startTime, {
        validators: [Validators.required],
      }),
      endTime: new FormControl(rosterDutyRawValue.endTime, {
        validators: [Validators.required],
      }),
      dutyName: new FormControl(rosterDutyRawValue.dutyName, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      dutyCategory: new FormControl(rosterDutyRawValue.dutyCategory),
      locationText: new FormControl(rosterDutyRawValue.locationText, {
        validators: [Validators.maxLength(255)],
      }),
      status: new FormControl(rosterDutyRawValue.status, {
        validators: [Validators.required],
      }),
      attendanceStatus: new FormControl(rosterDutyRawValue.attendanceStatus),
      assignedAt: new FormControl(rosterDutyRawValue.assignedAt),
      respondedAt: new FormControl(rosterDutyRawValue.respondedAt),
      declineReason: new FormControl(rosterDutyRawValue.declineReason, {
        validators: [Validators.maxLength(255)],
      }),
      rateAmount: new FormControl(rosterDutyRawValue.rateAmount, {
        validators: [Validators.min(0)],
      }),
      calculatedAmount: new FormControl(rosterDutyRawValue.calculatedAmount, {
        validators: [Validators.min(0)],
      }),
      paymentEligible: new FormControl(rosterDutyRawValue.paymentEligible),
      paymentGenerated: new FormControl(rosterDutyRawValue.paymentGenerated),
      notes: new FormControl(rosterDutyRawValue.notes),
      completionNotes: new FormControl(rosterDutyRawValue.completionNotes),
      extraData: new FormControl(rosterDutyRawValue.extraData),
      createdDate: new FormControl(rosterDutyRawValue.createdDate),
      createdBy: new FormControl(rosterDutyRawValue.createdBy, {
        validators: [Validators.maxLength(100)],
      }),
      lastModifiedDate: new FormControl(rosterDutyRawValue.lastModifiedDate),
      lastModifiedBy: new FormControl(rosterDutyRawValue.lastModifiedBy, {
        validators: [Validators.maxLength(100)],
      }),
      archived: new FormControl(rosterDutyRawValue.archived),
      assignedGranthi: new FormControl(rosterDutyRawValue.assignedGranthi, {
        validators: [Validators.required],
      }),
      booking: new FormControl(rosterDutyRawValue.booking),
      anandKarajBooking: new FormControl(rosterDutyRawValue.anandKarajBooking),
    });
  }

  getRosterDuty(form: RosterDutyFormGroup): IRosterDuty | NewRosterDuty {
    return this.convertRosterDutyRawValueToRosterDuty(form.getRawValue() as RosterDutyFormRawValue | NewRosterDutyFormRawValue);
  }

  resetForm(form: RosterDutyFormGroup, rosterDuty: RosterDutyFormGroupInput): void {
    const rosterDutyRawValue = this.convertRosterDutyToRosterDutyRawValue({ ...this.getFormDefaults(), ...rosterDuty });
    form.reset({
      ...rosterDutyRawValue,
      id: { value: rosterDutyRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): RosterDutyFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      startTime: currentTime,
      endTime: currentTime,
      assignedAt: currentTime,
      respondedAt: currentTime,
      paymentEligible: false,
      paymentGenerated: false,
      createdDate: currentTime,
      lastModifiedDate: currentTime,
      archived: false,
    };
  }

  private convertRosterDutyRawValueToRosterDuty(
    rawRosterDuty: RosterDutyFormRawValue | NewRosterDutyFormRawValue,
  ): IRosterDuty | NewRosterDuty {
    return {
      ...rawRosterDuty,
      startTime: dayjs(rawRosterDuty.startTime, DATE_TIME_FORMAT),
      endTime: dayjs(rawRosterDuty.endTime, DATE_TIME_FORMAT),
      assignedAt: dayjs(rawRosterDuty.assignedAt, DATE_TIME_FORMAT),
      respondedAt: dayjs(rawRosterDuty.respondedAt, DATE_TIME_FORMAT),
      createdDate: dayjs(rawRosterDuty.createdDate, DATE_TIME_FORMAT),
      lastModifiedDate: dayjs(rawRosterDuty.lastModifiedDate, DATE_TIME_FORMAT),
    };
  }

  private convertRosterDutyToRosterDutyRawValue(
    rosterDuty: IRosterDuty | (Partial<NewRosterDuty> & RosterDutyFormDefaults),
  ): RosterDutyFormRawValue | PartialWithRequiredKeyOf<NewRosterDutyFormRawValue> {
    return {
      ...rosterDuty,
      startTime: rosterDuty.startTime ? rosterDuty.startTime.format(DATE_TIME_FORMAT) : undefined,
      endTime: rosterDuty.endTime ? rosterDuty.endTime.format(DATE_TIME_FORMAT) : undefined,
      assignedAt: rosterDuty.assignedAt ? rosterDuty.assignedAt.format(DATE_TIME_FORMAT) : undefined,
      respondedAt: rosterDuty.respondedAt ? rosterDuty.respondedAt.format(DATE_TIME_FORMAT) : undefined,
      createdDate: rosterDuty.createdDate ? rosterDuty.createdDate.format(DATE_TIME_FORMAT) : undefined,
      lastModifiedDate: rosterDuty.lastModifiedDate ? rosterDuty.lastModifiedDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
