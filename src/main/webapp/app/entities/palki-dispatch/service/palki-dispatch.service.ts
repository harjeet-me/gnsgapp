import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IPalkiDispatch, NewPalkiDispatch } from '../palki-dispatch.model';

export type PartialUpdatePalkiDispatch = Partial<IPalkiDispatch> & Pick<IPalkiDispatch, 'id'>;

type RestOf<T extends IPalkiDispatch | NewPalkiDispatch> = Omit<T, 'dispatchDate' | 'pickupTime' | 'returnTime' | 'createdDate'> & {
  dispatchDate?: string | null;
  pickupTime?: string | null;
  returnTime?: string | null;
  createdDate?: string | null;
};

export type RestPalkiDispatch = RestOf<IPalkiDispatch>;

export type NewRestPalkiDispatch = RestOf<NewPalkiDispatch>;

export type PartialUpdateRestPalkiDispatch = RestOf<PartialUpdatePalkiDispatch>;

@Injectable()
export class PalkiDispatchesService {
  readonly palkiDispatchesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly palkiDispatchesResource = httpResource<RestPalkiDispatch[]>(() => {
    const params = this.palkiDispatchesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of palkiDispatch that have been fetched. It is updated when the palkiDispatchesResource emits a new value.
   * In case of error while fetching the palkiDispatches, the signal is set to an empty array.
   */
  readonly palkiDispatches = computed(() =>
    (this.palkiDispatchesResource.hasValue() ? this.palkiDispatchesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/palki-dispatches');

  protected convertValueFromServer(restPalkiDispatch: RestPalkiDispatch): IPalkiDispatch {
    return {
      ...restPalkiDispatch,
      dispatchDate: restPalkiDispatch.dispatchDate ? dayjs(restPalkiDispatch.dispatchDate) : undefined,
      pickupTime: restPalkiDispatch.pickupTime ? dayjs(restPalkiDispatch.pickupTime) : undefined,
      returnTime: restPalkiDispatch.returnTime ? dayjs(restPalkiDispatch.returnTime) : undefined,
      createdDate: restPalkiDispatch.createdDate ? dayjs(restPalkiDispatch.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class PalkiDispatchService extends PalkiDispatchesService {
  protected readonly http = inject(HttpClient);

  create(palkiDispatch: NewPalkiDispatch): Observable<IPalkiDispatch> {
    const copy = this.convertValueFromClient(palkiDispatch);
    return this.http.post<RestPalkiDispatch>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(palkiDispatch: IPalkiDispatch): Observable<IPalkiDispatch> {
    const copy = this.convertValueFromClient(palkiDispatch);
    return this.http
      .put<RestPalkiDispatch>(`${this.resourceUrl}/${encodeURIComponent(this.getPalkiDispatchIdentifier(palkiDispatch))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(palkiDispatch: PartialUpdatePalkiDispatch): Observable<IPalkiDispatch> {
    const copy = this.convertValueFromClient(palkiDispatch);
    return this.http
      .patch<RestPalkiDispatch>(`${this.resourceUrl}/${encodeURIComponent(this.getPalkiDispatchIdentifier(palkiDispatch))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IPalkiDispatch> {
    return this.http
      .get<RestPalkiDispatch>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IPalkiDispatch[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestPalkiDispatch[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getPalkiDispatchIdentifier(palkiDispatch: Pick<IPalkiDispatch, 'id'>): number {
    return palkiDispatch.id;
  }

  comparePalkiDispatch(o1: Pick<IPalkiDispatch, 'id'> | null, o2: Pick<IPalkiDispatch, 'id'> | null): boolean {
    return o1 && o2 ? this.getPalkiDispatchIdentifier(o1) === this.getPalkiDispatchIdentifier(o2) : o1 === o2;
  }

  addPalkiDispatchToCollectionIfMissing<Type extends Pick<IPalkiDispatch, 'id'>>(
    palkiDispatchCollection: Type[],
    ...palkiDispatchesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const palkiDispatches: Type[] = palkiDispatchesToCheck.filter(isPresent);
    if (palkiDispatches.length > 0) {
      const palkiDispatchCollectionIdentifiers = palkiDispatchCollection.map(palkiDispatchItem =>
        this.getPalkiDispatchIdentifier(palkiDispatchItem),
      );
      const palkiDispatchesToAdd = palkiDispatches.filter(palkiDispatchItem => {
        const palkiDispatchIdentifier = this.getPalkiDispatchIdentifier(palkiDispatchItem);
        if (palkiDispatchCollectionIdentifiers.includes(palkiDispatchIdentifier)) {
          return false;
        }
        palkiDispatchCollectionIdentifiers.push(palkiDispatchIdentifier);
        return true;
      });
      return [...palkiDispatchesToAdd, ...palkiDispatchCollection];
    }
    return palkiDispatchCollection;
  }

  protected convertValueFromClient<T extends IPalkiDispatch | NewPalkiDispatch | PartialUpdatePalkiDispatch>(palkiDispatch: T): RestOf<T> {
    return {
      ...palkiDispatch,
      dispatchDate: palkiDispatch.dispatchDate?.format(DATE_FORMAT) ?? null,
      pickupTime: palkiDispatch.pickupTime?.toJSON() ?? null,
      returnTime: palkiDispatch.returnTime?.toJSON() ?? null,
      createdDate: palkiDispatch.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestPalkiDispatch): IPalkiDispatch {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestPalkiDispatch[]): IPalkiDispatch[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
