import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IAuditEvent, NewAuditEvent } from '../audit-event.model';

export type PartialUpdateAuditEvent = Partial<IAuditEvent> & Pick<IAuditEvent, 'id'>;

type RestOf<T extends IAuditEvent | NewAuditEvent> = Omit<T, 'changedAt'> & {
  changedAt?: string | null;
};

export type RestAuditEvent = RestOf<IAuditEvent>;

export type NewRestAuditEvent = RestOf<NewAuditEvent>;

export type PartialUpdateRestAuditEvent = RestOf<PartialUpdateAuditEvent>;

@Injectable()
export class AuditEventsService {
  readonly auditEventsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly auditEventsResource = httpResource<RestAuditEvent[]>(() => {
    const params = this.auditEventsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of auditEvent that have been fetched. It is updated when the auditEventsResource emits a new value.
   * In case of error while fetching the auditEvents, the signal is set to an empty array.
   */
  readonly auditEvents = computed(() =>
    (this.auditEventsResource.hasValue() ? this.auditEventsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/audit-events');

  protected convertValueFromServer(restAuditEvent: RestAuditEvent): IAuditEvent {
    return {
      ...restAuditEvent,
      changedAt: restAuditEvent.changedAt ? dayjs(restAuditEvent.changedAt) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class AuditEventService extends AuditEventsService {
  protected readonly http = inject(HttpClient);

  create(auditEvent: NewAuditEvent): Observable<IAuditEvent> {
    const copy = this.convertValueFromClient(auditEvent);
    return this.http.post<RestAuditEvent>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(auditEvent: IAuditEvent): Observable<IAuditEvent> {
    const copy = this.convertValueFromClient(auditEvent);
    return this.http
      .put<RestAuditEvent>(`${this.resourceUrl}/${encodeURIComponent(this.getAuditEventIdentifier(auditEvent))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(auditEvent: PartialUpdateAuditEvent): Observable<IAuditEvent> {
    const copy = this.convertValueFromClient(auditEvent);
    return this.http
      .patch<RestAuditEvent>(`${this.resourceUrl}/${encodeURIComponent(this.getAuditEventIdentifier(auditEvent))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAuditEvent> {
    return this.http
      .get<RestAuditEvent>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAuditEvent[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAuditEvent[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAuditEventIdentifier(auditEvent: Pick<IAuditEvent, 'id'>): number {
    return auditEvent.id;
  }

  compareAuditEvent(o1: Pick<IAuditEvent, 'id'> | null, o2: Pick<IAuditEvent, 'id'> | null): boolean {
    return o1 && o2 ? this.getAuditEventIdentifier(o1) === this.getAuditEventIdentifier(o2) : o1 === o2;
  }

  addAuditEventToCollectionIfMissing<Type extends Pick<IAuditEvent, 'id'>>(
    auditEventCollection: Type[],
    ...auditEventsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const auditEvents: Type[] = auditEventsToCheck.filter(isPresent);
    if (auditEvents.length > 0) {
      const auditEventCollectionIdentifiers = auditEventCollection.map(auditEventItem => this.getAuditEventIdentifier(auditEventItem));
      const auditEventsToAdd = auditEvents.filter(auditEventItem => {
        const auditEventIdentifier = this.getAuditEventIdentifier(auditEventItem);
        if (auditEventCollectionIdentifiers.includes(auditEventIdentifier)) {
          return false;
        }
        auditEventCollectionIdentifiers.push(auditEventIdentifier);
        return true;
      });
      return [...auditEventsToAdd, ...auditEventCollection];
    }
    return auditEventCollection;
  }

  protected convertValueFromClient<T extends IAuditEvent | NewAuditEvent | PartialUpdateAuditEvent>(auditEvent: T): RestOf<T> {
    return {
      ...auditEvent,
      changedAt: auditEvent.changedAt?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAuditEvent): IAuditEvent {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAuditEvent[]): IAuditEvent[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
