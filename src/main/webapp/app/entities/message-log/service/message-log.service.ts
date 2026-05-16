import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IMessageLog, NewMessageLog } from '../message-log.model';

export type PartialUpdateMessageLog = Partial<IMessageLog> & Pick<IMessageLog, 'id'>;

type RestOf<T extends IMessageLog | NewMessageLog> = Omit<T, 'sentAt' | 'createdDate'> & {
  sentAt?: string | null;
  createdDate?: string | null;
};

export type RestMessageLog = RestOf<IMessageLog>;

export type NewRestMessageLog = RestOf<NewMessageLog>;

export type PartialUpdateRestMessageLog = RestOf<PartialUpdateMessageLog>;

@Injectable()
export class MessageLogsService {
  readonly messageLogsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly messageLogsResource = httpResource<RestMessageLog[]>(() => {
    const params = this.messageLogsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of messageLog that have been fetched. It is updated when the messageLogsResource emits a new value.
   * In case of error while fetching the messageLogs, the signal is set to an empty array.
   */
  readonly messageLogs = computed(() =>
    (this.messageLogsResource.hasValue() ? this.messageLogsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/message-logs');

  protected convertValueFromServer(restMessageLog: RestMessageLog): IMessageLog {
    return {
      ...restMessageLog,
      sentAt: restMessageLog.sentAt ? dayjs(restMessageLog.sentAt) : undefined,
      createdDate: restMessageLog.createdDate ? dayjs(restMessageLog.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class MessageLogService extends MessageLogsService {
  protected readonly http = inject(HttpClient);

  create(messageLog: NewMessageLog): Observable<IMessageLog> {
    const copy = this.convertValueFromClient(messageLog);
    return this.http.post<RestMessageLog>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(messageLog: IMessageLog): Observable<IMessageLog> {
    const copy = this.convertValueFromClient(messageLog);
    return this.http
      .put<RestMessageLog>(`${this.resourceUrl}/${encodeURIComponent(this.getMessageLogIdentifier(messageLog))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(messageLog: PartialUpdateMessageLog): Observable<IMessageLog> {
    const copy = this.convertValueFromClient(messageLog);
    return this.http
      .patch<RestMessageLog>(`${this.resourceUrl}/${encodeURIComponent(this.getMessageLogIdentifier(messageLog))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IMessageLog> {
    return this.http
      .get<RestMessageLog>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IMessageLog[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMessageLog[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getMessageLogIdentifier(messageLog: Pick<IMessageLog, 'id'>): number {
    return messageLog.id;
  }

  compareMessageLog(o1: Pick<IMessageLog, 'id'> | null, o2: Pick<IMessageLog, 'id'> | null): boolean {
    return o1 && o2 ? this.getMessageLogIdentifier(o1) === this.getMessageLogIdentifier(o2) : o1 === o2;
  }

  addMessageLogToCollectionIfMissing<Type extends Pick<IMessageLog, 'id'>>(
    messageLogCollection: Type[],
    ...messageLogsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const messageLogs: Type[] = messageLogsToCheck.filter(isPresent);
    if (messageLogs.length > 0) {
      const messageLogCollectionIdentifiers = messageLogCollection.map(messageLogItem => this.getMessageLogIdentifier(messageLogItem));
      const messageLogsToAdd = messageLogs.filter(messageLogItem => {
        const messageLogIdentifier = this.getMessageLogIdentifier(messageLogItem);
        if (messageLogCollectionIdentifiers.includes(messageLogIdentifier)) {
          return false;
        }
        messageLogCollectionIdentifiers.push(messageLogIdentifier);
        return true;
      });
      return [...messageLogsToAdd, ...messageLogCollection];
    }
    return messageLogCollection;
  }

  protected convertValueFromClient<T extends IMessageLog | NewMessageLog | PartialUpdateMessageLog>(messageLog: T): RestOf<T> {
    return {
      ...messageLog,
      sentAt: messageLog.sentAt?.toJSON() ?? null,
      createdDate: messageLog.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestMessageLog): IMessageLog {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestMessageLog[]): IMessageLog[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
