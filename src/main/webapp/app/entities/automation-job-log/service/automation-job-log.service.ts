import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IAutomationJobLog, NewAutomationJobLog } from '../automation-job-log.model';

export type PartialUpdateAutomationJobLog = Partial<IAutomationJobLog> & Pick<IAutomationJobLog, 'id'>;

type RestOf<T extends IAutomationJobLog | NewAutomationJobLog> = Omit<T, 'startedAt' | 'finishedAt' | 'createdDate'> & {
  startedAt?: string | null;
  finishedAt?: string | null;
  createdDate?: string | null;
};

export type RestAutomationJobLog = RestOf<IAutomationJobLog>;

export type NewRestAutomationJobLog = RestOf<NewAutomationJobLog>;

export type PartialUpdateRestAutomationJobLog = RestOf<PartialUpdateAutomationJobLog>;

@Injectable()
export class AutomationJobLogsService {
  readonly automationJobLogsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly automationJobLogsResource = httpResource<RestAutomationJobLog[]>(() => {
    const params = this.automationJobLogsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of automationJobLog that have been fetched. It is updated when the automationJobLogsResource emits a new value.
   * In case of error while fetching the automationJobLogs, the signal is set to an empty array.
   */
  readonly automationJobLogs = computed(() =>
    (this.automationJobLogsResource.hasValue() ? this.automationJobLogsResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/automation-job-logs');

  protected convertValueFromServer(restAutomationJobLog: RestAutomationJobLog): IAutomationJobLog {
    return {
      ...restAutomationJobLog,
      startedAt: restAutomationJobLog.startedAt ? dayjs(restAutomationJobLog.startedAt) : undefined,
      finishedAt: restAutomationJobLog.finishedAt ? dayjs(restAutomationJobLog.finishedAt) : undefined,
      createdDate: restAutomationJobLog.createdDate ? dayjs(restAutomationJobLog.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class AutomationJobLogService extends AutomationJobLogsService {
  protected readonly http = inject(HttpClient);

  create(automationJobLog: NewAutomationJobLog): Observable<IAutomationJobLog> {
    const copy = this.convertValueFromClient(automationJobLog);
    return this.http.post<RestAutomationJobLog>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(automationJobLog: IAutomationJobLog): Observable<IAutomationJobLog> {
    const copy = this.convertValueFromClient(automationJobLog);
    return this.http
      .put<RestAutomationJobLog>(`${this.resourceUrl}/${encodeURIComponent(this.getAutomationJobLogIdentifier(automationJobLog))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(automationJobLog: PartialUpdateAutomationJobLog): Observable<IAutomationJobLog> {
    const copy = this.convertValueFromClient(automationJobLog);
    return this.http
      .patch<RestAutomationJobLog>(`${this.resourceUrl}/${encodeURIComponent(this.getAutomationJobLogIdentifier(automationJobLog))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAutomationJobLog> {
    return this.http
      .get<RestAutomationJobLog>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAutomationJobLog[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAutomationJobLog[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAutomationJobLogIdentifier(automationJobLog: Pick<IAutomationJobLog, 'id'>): number {
    return automationJobLog.id;
  }

  compareAutomationJobLog(o1: Pick<IAutomationJobLog, 'id'> | null, o2: Pick<IAutomationJobLog, 'id'> | null): boolean {
    return o1 && o2 ? this.getAutomationJobLogIdentifier(o1) === this.getAutomationJobLogIdentifier(o2) : o1 === o2;
  }

  addAutomationJobLogToCollectionIfMissing<Type extends Pick<IAutomationJobLog, 'id'>>(
    automationJobLogCollection: Type[],
    ...automationJobLogsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const automationJobLogs: Type[] = automationJobLogsToCheck.filter(isPresent);
    if (automationJobLogs.length > 0) {
      const automationJobLogCollectionIdentifiers = automationJobLogCollection.map(automationJobLogItem =>
        this.getAutomationJobLogIdentifier(automationJobLogItem),
      );
      const automationJobLogsToAdd = automationJobLogs.filter(automationJobLogItem => {
        const automationJobLogIdentifier = this.getAutomationJobLogIdentifier(automationJobLogItem);
        if (automationJobLogCollectionIdentifiers.includes(automationJobLogIdentifier)) {
          return false;
        }
        automationJobLogCollectionIdentifiers.push(automationJobLogIdentifier);
        return true;
      });
      return [...automationJobLogsToAdd, ...automationJobLogCollection];
    }
    return automationJobLogCollection;
  }

  protected convertValueFromClient<T extends IAutomationJobLog | NewAutomationJobLog | PartialUpdateAutomationJobLog>(
    automationJobLog: T,
  ): RestOf<T> {
    return {
      ...automationJobLog,
      startedAt: automationJobLog.startedAt?.toJSON() ?? null,
      finishedAt: automationJobLog.finishedAt?.toJSON() ?? null,
      createdDate: automationJobLog.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAutomationJobLog): IAutomationJobLog {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAutomationJobLog[]): IAutomationJobLog[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
