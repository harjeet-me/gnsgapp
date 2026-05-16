import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { ICalendarEvent, NewCalendarEvent } from '../calendar-event.model';

export type PartialUpdateCalendarEvent = Partial<ICalendarEvent> & Pick<ICalendarEvent, 'id'>;

type RestOf<T extends ICalendarEvent | NewCalendarEvent> = Omit<T, 'startDateTime' | 'endDateTime' | 'createdDate' | 'lastModifiedDate'> & {
  startDateTime?: string | null;
  endDateTime?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

export type RestCalendarEvent = RestOf<ICalendarEvent>;

export type NewRestCalendarEvent = RestOf<NewCalendarEvent>;

export type PartialUpdateRestCalendarEvent = RestOf<PartialUpdateCalendarEvent>;

@Injectable()
export class CalendarEventsService {
  readonly calendarEventsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly calendarEventsResource = httpResource<RestCalendarEvent[]>(() => {
    const params = this.calendarEventsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of calendarEvent that have been fetched. It is updated when the calendarEventsResource emits a new value.
   * In case of error while fetching the calendarEvents, the signal is set to an empty array.
   */
  readonly calendarEvents = computed(() =>
    (this.calendarEventsResource.hasValue() ? this.calendarEventsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/calendar-events');

  protected convertValueFromServer(restCalendarEvent: RestCalendarEvent): ICalendarEvent {
    return {
      ...restCalendarEvent,
      startDateTime: restCalendarEvent.startDateTime ? dayjs(restCalendarEvent.startDateTime) : undefined,
      endDateTime: restCalendarEvent.endDateTime ? dayjs(restCalendarEvent.endDateTime) : undefined,
      createdDate: restCalendarEvent.createdDate ? dayjs(restCalendarEvent.createdDate) : undefined,
      lastModifiedDate: restCalendarEvent.lastModifiedDate ? dayjs(restCalendarEvent.lastModifiedDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class CalendarEventService extends CalendarEventsService {
  protected readonly http = inject(HttpClient);

  create(calendarEvent: NewCalendarEvent): Observable<ICalendarEvent> {
    const copy = this.convertValueFromClient(calendarEvent);
    return this.http.post<RestCalendarEvent>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(calendarEvent: ICalendarEvent): Observable<ICalendarEvent> {
    const copy = this.convertValueFromClient(calendarEvent);
    return this.http
      .put<RestCalendarEvent>(`${this.resourceUrl}/${encodeURIComponent(this.getCalendarEventIdentifier(calendarEvent))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(calendarEvent: PartialUpdateCalendarEvent): Observable<ICalendarEvent> {
    const copy = this.convertValueFromClient(calendarEvent);
    return this.http
      .patch<RestCalendarEvent>(`${this.resourceUrl}/${encodeURIComponent(this.getCalendarEventIdentifier(calendarEvent))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ICalendarEvent> {
    return this.http
      .get<RestCalendarEvent>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ICalendarEvent[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestCalendarEvent[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getCalendarEventIdentifier(calendarEvent: Pick<ICalendarEvent, 'id'>): number {
    return calendarEvent.id;
  }

  compareCalendarEvent(o1: Pick<ICalendarEvent, 'id'> | null, o2: Pick<ICalendarEvent, 'id'> | null): boolean {
    return o1 && o2 ? this.getCalendarEventIdentifier(o1) === this.getCalendarEventIdentifier(o2) : o1 === o2;
  }

  addCalendarEventToCollectionIfMissing<Type extends Pick<ICalendarEvent, 'id'>>(
    calendarEventCollection: Type[],
    ...calendarEventsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const calendarEvents: Type[] = calendarEventsToCheck.filter(isPresent);
    if (calendarEvents.length > 0) {
      const calendarEventCollectionIdentifiers = calendarEventCollection.map(calendarEventItem =>
        this.getCalendarEventIdentifier(calendarEventItem),
      );
      const calendarEventsToAdd = calendarEvents.filter(calendarEventItem => {
        const calendarEventIdentifier = this.getCalendarEventIdentifier(calendarEventItem);
        if (calendarEventCollectionIdentifiers.includes(calendarEventIdentifier)) {
          return false;
        }
        calendarEventCollectionIdentifiers.push(calendarEventIdentifier);
        return true;
      });
      return [...calendarEventsToAdd, ...calendarEventCollection];
    }
    return calendarEventCollection;
  }

  protected convertValueFromClient<T extends ICalendarEvent | NewCalendarEvent | PartialUpdateCalendarEvent>(calendarEvent: T): RestOf<T> {
    return {
      ...calendarEvent,
      startDateTime: calendarEvent.startDateTime?.toJSON() ?? null,
      endDateTime: calendarEvent.endDateTime?.toJSON() ?? null,
      createdDate: calendarEvent.createdDate?.toJSON() ?? null,
      lastModifiedDate: calendarEvent.lastModifiedDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestCalendarEvent): ICalendarEvent {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestCalendarEvent[]): ICalendarEvent[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
