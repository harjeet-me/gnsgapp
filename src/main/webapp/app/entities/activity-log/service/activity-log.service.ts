import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IActivityLog, NewActivityLog } from '../activity-log.model';

export type PartialUpdateActivityLog = Partial<IActivityLog> & Pick<IActivityLog, 'id'>;

type RestOf<T extends IActivityLog | NewActivityLog> = Omit<T, 'performedAt' | 'createdDate'> & {
  performedAt?: string | null;
  createdDate?: string | null;
};

export type RestActivityLog = RestOf<IActivityLog>;

export type NewRestActivityLog = RestOf<NewActivityLog>;

export type PartialUpdateRestActivityLog = RestOf<PartialUpdateActivityLog>;

@Injectable()
export class ActivityLogsService {
  readonly activityLogsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly activityLogsResource = httpResource<RestActivityLog[]>(() => {
    const params = this.activityLogsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of activityLog that have been fetched. It is updated when the activityLogsResource emits a new value.
   * In case of error while fetching the activityLogs, the signal is set to an empty array.
   */
  readonly activityLogs = computed(() =>
    (this.activityLogsResource.hasValue() ? this.activityLogsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/activity-logs');

  protected convertValueFromServer(restActivityLog: RestActivityLog): IActivityLog {
    return {
      ...restActivityLog,
      performedAt: restActivityLog.performedAt ? dayjs(restActivityLog.performedAt) : undefined,
      createdDate: restActivityLog.createdDate ? dayjs(restActivityLog.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class ActivityLogService extends ActivityLogsService {
  protected readonly http = inject(HttpClient);

  create(activityLog: NewActivityLog): Observable<IActivityLog> {
    const copy = this.convertValueFromClient(activityLog);
    return this.http.post<RestActivityLog>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(activityLog: IActivityLog): Observable<IActivityLog> {
    const copy = this.convertValueFromClient(activityLog);
    return this.http
      .put<RestActivityLog>(`${this.resourceUrl}/${encodeURIComponent(this.getActivityLogIdentifier(activityLog))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(activityLog: PartialUpdateActivityLog): Observable<IActivityLog> {
    const copy = this.convertValueFromClient(activityLog);
    return this.http
      .patch<RestActivityLog>(`${this.resourceUrl}/${encodeURIComponent(this.getActivityLogIdentifier(activityLog))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IActivityLog> {
    return this.http
      .get<RestActivityLog>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IActivityLog[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestActivityLog[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getActivityLogIdentifier(activityLog: Pick<IActivityLog, 'id'>): number {
    return activityLog.id;
  }

  compareActivityLog(o1: Pick<IActivityLog, 'id'> | null, o2: Pick<IActivityLog, 'id'> | null): boolean {
    return o1 && o2 ? this.getActivityLogIdentifier(o1) === this.getActivityLogIdentifier(o2) : o1 === o2;
  }

  addActivityLogToCollectionIfMissing<Type extends Pick<IActivityLog, 'id'>>(
    activityLogCollection: Type[],
    ...activityLogsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const activityLogs: Type[] = activityLogsToCheck.filter(isPresent);
    if (activityLogs.length > 0) {
      const activityLogCollectionIdentifiers = activityLogCollection.map(activityLogItem => this.getActivityLogIdentifier(activityLogItem));
      const activityLogsToAdd = activityLogs.filter(activityLogItem => {
        const activityLogIdentifier = this.getActivityLogIdentifier(activityLogItem);
        if (activityLogCollectionIdentifiers.includes(activityLogIdentifier)) {
          return false;
        }
        activityLogCollectionIdentifiers.push(activityLogIdentifier);
        return true;
      });
      return [...activityLogsToAdd, ...activityLogCollection];
    }
    return activityLogCollection;
  }

  protected convertValueFromClient<T extends IActivityLog | NewActivityLog | PartialUpdateActivityLog>(activityLog: T): RestOf<T> {
    return {
      ...activityLog,
      performedAt: activityLog.performedAt?.toJSON() ?? null,
      createdDate: activityLog.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestActivityLog): IActivityLog {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestActivityLog[]): IActivityLog[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
