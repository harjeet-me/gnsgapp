import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IRosterDuty, NewRosterDuty } from '../roster-duty.model';

export type PartialUpdateRosterDuty = Partial<IRosterDuty> & Pick<IRosterDuty, 'id'>;

type RestOf<T extends IRosterDuty | NewRosterDuty> = Omit<
  T,
  'dutyDate' | 'startTime' | 'endTime' | 'assignedAt' | 'respondedAt' | 'createdDate' | 'lastModifiedDate'
> & {
  dutyDate?: string | null;
  startTime?: string | null;
  endTime?: string | null;
  assignedAt?: string | null;
  respondedAt?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

export type RestRosterDuty = RestOf<IRosterDuty>;

export type NewRestRosterDuty = RestOf<NewRosterDuty>;

export type PartialUpdateRestRosterDuty = RestOf<PartialUpdateRosterDuty>;

@Injectable()
export class RosterDutiesService {
  readonly rosterDutiesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly rosterDutiesResource = httpResource<RestRosterDuty[]>(() => {
    const params = this.rosterDutiesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of rosterDuty that have been fetched. It is updated when the rosterDutiesResource emits a new value.
   * In case of error while fetching the rosterDuties, the signal is set to an empty array.
   */
  readonly rosterDuties = computed(() =>
    (this.rosterDutiesResource.hasValue() ? this.rosterDutiesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/roster-duties');

  protected convertValueFromServer(restRosterDuty: RestRosterDuty): IRosterDuty {
    return {
      ...restRosterDuty,
      dutyDate: restRosterDuty.dutyDate ? dayjs(restRosterDuty.dutyDate) : undefined,
      startTime: restRosterDuty.startTime ? dayjs(restRosterDuty.startTime) : undefined,
      endTime: restRosterDuty.endTime ? dayjs(restRosterDuty.endTime) : undefined,
      assignedAt: restRosterDuty.assignedAt ? dayjs(restRosterDuty.assignedAt) : undefined,
      respondedAt: restRosterDuty.respondedAt ? dayjs(restRosterDuty.respondedAt) : undefined,
      createdDate: restRosterDuty.createdDate ? dayjs(restRosterDuty.createdDate) : undefined,
      lastModifiedDate: restRosterDuty.lastModifiedDate ? dayjs(restRosterDuty.lastModifiedDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class RosterDutyService extends RosterDutiesService {
  protected readonly http = inject(HttpClient);

  create(rosterDuty: NewRosterDuty): Observable<IRosterDuty> {
    const copy = this.convertValueFromClient(rosterDuty);
    return this.http.post<RestRosterDuty>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(rosterDuty: IRosterDuty): Observable<IRosterDuty> {
    const copy = this.convertValueFromClient(rosterDuty);
    return this.http
      .put<RestRosterDuty>(`${this.resourceUrl}/${encodeURIComponent(this.getRosterDutyIdentifier(rosterDuty))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(rosterDuty: PartialUpdateRosterDuty): Observable<IRosterDuty> {
    const copy = this.convertValueFromClient(rosterDuty);
    return this.http
      .patch<RestRosterDuty>(`${this.resourceUrl}/${encodeURIComponent(this.getRosterDutyIdentifier(rosterDuty))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IRosterDuty> {
    return this.http
      .get<RestRosterDuty>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IRosterDuty[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRosterDuty[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getRosterDutyIdentifier(rosterDuty: Pick<IRosterDuty, 'id'>): number {
    return rosterDuty.id;
  }

  compareRosterDuty(o1: Pick<IRosterDuty, 'id'> | null, o2: Pick<IRosterDuty, 'id'> | null): boolean {
    return o1 && o2 ? this.getRosterDutyIdentifier(o1) === this.getRosterDutyIdentifier(o2) : o1 === o2;
  }

  addRosterDutyToCollectionIfMissing<Type extends Pick<IRosterDuty, 'id'>>(
    rosterDutyCollection: Type[],
    ...rosterDutiesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const rosterDuties: Type[] = rosterDutiesToCheck.filter(isPresent);
    if (rosterDuties.length > 0) {
      const rosterDutyCollectionIdentifiers = rosterDutyCollection.map(rosterDutyItem => this.getRosterDutyIdentifier(rosterDutyItem));
      const rosterDutiesToAdd = rosterDuties.filter(rosterDutyItem => {
        const rosterDutyIdentifier = this.getRosterDutyIdentifier(rosterDutyItem);
        if (rosterDutyCollectionIdentifiers.includes(rosterDutyIdentifier)) {
          return false;
        }
        rosterDutyCollectionIdentifiers.push(rosterDutyIdentifier);
        return true;
      });
      return [...rosterDutiesToAdd, ...rosterDutyCollection];
    }
    return rosterDutyCollection;
  }

  protected convertValueFromClient<T extends IRosterDuty | NewRosterDuty | PartialUpdateRosterDuty>(rosterDuty: T): RestOf<T> {
    return {
      ...rosterDuty,
      dutyDate: rosterDuty.dutyDate?.format(DATE_FORMAT) ?? null,
      startTime: rosterDuty.startTime?.toJSON() ?? null,
      endTime: rosterDuty.endTime?.toJSON() ?? null,
      assignedAt: rosterDuty.assignedAt?.toJSON() ?? null,
      respondedAt: rosterDuty.respondedAt?.toJSON() ?? null,
      createdDate: rosterDuty.createdDate?.toJSON() ?? null,
      lastModifiedDate: rosterDuty.lastModifiedDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestRosterDuty): IRosterDuty {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestRosterDuty[]): IRosterDuty[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
