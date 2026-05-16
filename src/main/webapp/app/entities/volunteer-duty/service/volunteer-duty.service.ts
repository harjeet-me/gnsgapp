import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IVolunteerDuty, NewVolunteerDuty } from '../volunteer-duty.model';

export type PartialUpdateVolunteerDuty = Partial<IVolunteerDuty> & Pick<IVolunteerDuty, 'id'>;

type RestOf<T extends IVolunteerDuty | NewVolunteerDuty> = Omit<T, 'dutyDate' | 'startTime' | 'endTime' | 'createdDate'> & {
  dutyDate?: string | null;
  startTime?: string | null;
  endTime?: string | null;
  createdDate?: string | null;
};

export type RestVolunteerDuty = RestOf<IVolunteerDuty>;

export type NewRestVolunteerDuty = RestOf<NewVolunteerDuty>;

export type PartialUpdateRestVolunteerDuty = RestOf<PartialUpdateVolunteerDuty>;

@Injectable()
export class VolunteerDutiesService {
  readonly volunteerDutiesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly volunteerDutiesResource = httpResource<RestVolunteerDuty[]>(() => {
    const params = this.volunteerDutiesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of volunteerDuty that have been fetched. It is updated when the volunteerDutiesResource emits a new value.
   * In case of error while fetching the volunteerDuties, the signal is set to an empty array.
   */
  readonly volunteerDuties = computed(() =>
    (this.volunteerDutiesResource.hasValue() ? this.volunteerDutiesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/volunteer-duties');

  protected convertValueFromServer(restVolunteerDuty: RestVolunteerDuty): IVolunteerDuty {
    return {
      ...restVolunteerDuty,
      dutyDate: restVolunteerDuty.dutyDate ? dayjs(restVolunteerDuty.dutyDate) : undefined,
      startTime: restVolunteerDuty.startTime ? dayjs(restVolunteerDuty.startTime) : undefined,
      endTime: restVolunteerDuty.endTime ? dayjs(restVolunteerDuty.endTime) : undefined,
      createdDate: restVolunteerDuty.createdDate ? dayjs(restVolunteerDuty.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class VolunteerDutyService extends VolunteerDutiesService {
  protected readonly http = inject(HttpClient);

  create(volunteerDuty: NewVolunteerDuty): Observable<IVolunteerDuty> {
    const copy = this.convertValueFromClient(volunteerDuty);
    return this.http.post<RestVolunteerDuty>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(volunteerDuty: IVolunteerDuty): Observable<IVolunteerDuty> {
    const copy = this.convertValueFromClient(volunteerDuty);
    return this.http
      .put<RestVolunteerDuty>(`${this.resourceUrl}/${encodeURIComponent(this.getVolunteerDutyIdentifier(volunteerDuty))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(volunteerDuty: PartialUpdateVolunteerDuty): Observable<IVolunteerDuty> {
    const copy = this.convertValueFromClient(volunteerDuty);
    return this.http
      .patch<RestVolunteerDuty>(`${this.resourceUrl}/${encodeURIComponent(this.getVolunteerDutyIdentifier(volunteerDuty))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IVolunteerDuty> {
    return this.http
      .get<RestVolunteerDuty>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IVolunteerDuty[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestVolunteerDuty[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getVolunteerDutyIdentifier(volunteerDuty: Pick<IVolunteerDuty, 'id'>): number {
    return volunteerDuty.id;
  }

  compareVolunteerDuty(o1: Pick<IVolunteerDuty, 'id'> | null, o2: Pick<IVolunteerDuty, 'id'> | null): boolean {
    return o1 && o2 ? this.getVolunteerDutyIdentifier(o1) === this.getVolunteerDutyIdentifier(o2) : o1 === o2;
  }

  addVolunteerDutyToCollectionIfMissing<Type extends Pick<IVolunteerDuty, 'id'>>(
    volunteerDutyCollection: Type[],
    ...volunteerDutiesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const volunteerDuties: Type[] = volunteerDutiesToCheck.filter(isPresent);
    if (volunteerDuties.length > 0) {
      const volunteerDutyCollectionIdentifiers = volunteerDutyCollection.map(volunteerDutyItem =>
        this.getVolunteerDutyIdentifier(volunteerDutyItem),
      );
      const volunteerDutiesToAdd = volunteerDuties.filter(volunteerDutyItem => {
        const volunteerDutyIdentifier = this.getVolunteerDutyIdentifier(volunteerDutyItem);
        if (volunteerDutyCollectionIdentifiers.includes(volunteerDutyIdentifier)) {
          return false;
        }
        volunteerDutyCollectionIdentifiers.push(volunteerDutyIdentifier);
        return true;
      });
      return [...volunteerDutiesToAdd, ...volunteerDutyCollection];
    }
    return volunteerDutyCollection;
  }

  protected convertValueFromClient<T extends IVolunteerDuty | NewVolunteerDuty | PartialUpdateVolunteerDuty>(volunteerDuty: T): RestOf<T> {
    return {
      ...volunteerDuty,
      dutyDate: volunteerDuty.dutyDate?.format(DATE_FORMAT) ?? null,
      startTime: volunteerDuty.startTime?.toJSON() ?? null,
      endTime: volunteerDuty.endTime?.toJSON() ?? null,
      createdDate: volunteerDuty.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestVolunteerDuty): IVolunteerDuty {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestVolunteerDuty[]): IVolunteerDuty[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
