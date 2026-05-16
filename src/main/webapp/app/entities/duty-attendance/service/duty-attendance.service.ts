import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IDutyAttendance, NewDutyAttendance } from '../duty-attendance.model';

export type PartialUpdateDutyAttendance = Partial<IDutyAttendance> & Pick<IDutyAttendance, 'id'>;

type RestOf<T extends IDutyAttendance | NewDutyAttendance> = Omit<T, 'attendanceDate' | 'checkInTime' | 'checkOutTime' | 'createdDate'> & {
  attendanceDate?: string | null;
  checkInTime?: string | null;
  checkOutTime?: string | null;
  createdDate?: string | null;
};

export type RestDutyAttendance = RestOf<IDutyAttendance>;

export type NewRestDutyAttendance = RestOf<NewDutyAttendance>;

export type PartialUpdateRestDutyAttendance = RestOf<PartialUpdateDutyAttendance>;

@Injectable()
export class DutyAttendancesService {
  readonly dutyAttendancesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly dutyAttendancesResource = httpResource<RestDutyAttendance[]>(() => {
    const params = this.dutyAttendancesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of dutyAttendance that have been fetched. It is updated when the dutyAttendancesResource emits a new value.
   * In case of error while fetching the dutyAttendances, the signal is set to an empty array.
   */
  readonly dutyAttendances = computed(() =>
    (this.dutyAttendancesResource.hasValue() ? this.dutyAttendancesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/duty-attendances');

  protected convertValueFromServer(restDutyAttendance: RestDutyAttendance): IDutyAttendance {
    return {
      ...restDutyAttendance,
      attendanceDate: restDutyAttendance.attendanceDate ? dayjs(restDutyAttendance.attendanceDate) : undefined,
      checkInTime: restDutyAttendance.checkInTime ? dayjs(restDutyAttendance.checkInTime) : undefined,
      checkOutTime: restDutyAttendance.checkOutTime ? dayjs(restDutyAttendance.checkOutTime) : undefined,
      createdDate: restDutyAttendance.createdDate ? dayjs(restDutyAttendance.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class DutyAttendanceService extends DutyAttendancesService {
  protected readonly http = inject(HttpClient);

  create(dutyAttendance: NewDutyAttendance): Observable<IDutyAttendance> {
    const copy = this.convertValueFromClient(dutyAttendance);
    return this.http.post<RestDutyAttendance>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(dutyAttendance: IDutyAttendance): Observable<IDutyAttendance> {
    const copy = this.convertValueFromClient(dutyAttendance);
    return this.http
      .put<RestDutyAttendance>(`${this.resourceUrl}/${encodeURIComponent(this.getDutyAttendanceIdentifier(dutyAttendance))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(dutyAttendance: PartialUpdateDutyAttendance): Observable<IDutyAttendance> {
    const copy = this.convertValueFromClient(dutyAttendance);
    return this.http
      .patch<RestDutyAttendance>(`${this.resourceUrl}/${encodeURIComponent(this.getDutyAttendanceIdentifier(dutyAttendance))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IDutyAttendance> {
    return this.http
      .get<RestDutyAttendance>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IDutyAttendance[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestDutyAttendance[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getDutyAttendanceIdentifier(dutyAttendance: Pick<IDutyAttendance, 'id'>): number {
    return dutyAttendance.id;
  }

  compareDutyAttendance(o1: Pick<IDutyAttendance, 'id'> | null, o2: Pick<IDutyAttendance, 'id'> | null): boolean {
    return o1 && o2 ? this.getDutyAttendanceIdentifier(o1) === this.getDutyAttendanceIdentifier(o2) : o1 === o2;
  }

  addDutyAttendanceToCollectionIfMissing<Type extends Pick<IDutyAttendance, 'id'>>(
    dutyAttendanceCollection: Type[],
    ...dutyAttendancesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const dutyAttendances: Type[] = dutyAttendancesToCheck.filter(isPresent);
    if (dutyAttendances.length > 0) {
      const dutyAttendanceCollectionIdentifiers = dutyAttendanceCollection.map(dutyAttendanceItem =>
        this.getDutyAttendanceIdentifier(dutyAttendanceItem),
      );
      const dutyAttendancesToAdd = dutyAttendances.filter(dutyAttendanceItem => {
        const dutyAttendanceIdentifier = this.getDutyAttendanceIdentifier(dutyAttendanceItem);
        if (dutyAttendanceCollectionIdentifiers.includes(dutyAttendanceIdentifier)) {
          return false;
        }
        dutyAttendanceCollectionIdentifiers.push(dutyAttendanceIdentifier);
        return true;
      });
      return [...dutyAttendancesToAdd, ...dutyAttendanceCollection];
    }
    return dutyAttendanceCollection;
  }

  protected convertValueFromClient<T extends IDutyAttendance | NewDutyAttendance | PartialUpdateDutyAttendance>(
    dutyAttendance: T,
  ): RestOf<T> {
    return {
      ...dutyAttendance,
      attendanceDate: dutyAttendance.attendanceDate?.format(DATE_FORMAT) ?? null,
      checkInTime: dutyAttendance.checkInTime?.toJSON() ?? null,
      checkOutTime: dutyAttendance.checkOutTime?.toJSON() ?? null,
      createdDate: dutyAttendance.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestDutyAttendance): IDutyAttendance {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestDutyAttendance[]): IDutyAttendance[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
