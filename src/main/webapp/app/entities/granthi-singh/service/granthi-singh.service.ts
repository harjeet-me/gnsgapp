import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IGranthiSingh, NewGranthiSingh } from '../granthi-singh.model';

export type PartialUpdateGranthiSingh = Partial<IGranthiSingh> & Pick<IGranthiSingh, 'id'>;

type RestOf<T extends IGranthiSingh | NewGranthiSingh> = Omit<T, 'createdDate' | 'lastModifiedDate'> & {
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

export type RestGranthiSingh = RestOf<IGranthiSingh>;

export type NewRestGranthiSingh = RestOf<NewGranthiSingh>;

export type PartialUpdateRestGranthiSingh = RestOf<PartialUpdateGranthiSingh>;

@Injectable()
export class GranthiSinghsService {
  readonly granthiSinghsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly granthiSinghsResource = httpResource<RestGranthiSingh[]>(() => {
    const params = this.granthiSinghsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of granthiSingh that have been fetched. It is updated when the granthiSinghsResource emits a new value.
   * In case of error while fetching the granthiSinghs, the signal is set to an empty array.
   */
  readonly granthiSinghs = computed(() =>
    (this.granthiSinghsResource.hasValue() ? this.granthiSinghsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/granthi-singhs');

  protected convertValueFromServer(restGranthiSingh: RestGranthiSingh): IGranthiSingh {
    return {
      ...restGranthiSingh,
      createdDate: restGranthiSingh.createdDate ? dayjs(restGranthiSingh.createdDate) : undefined,
      lastModifiedDate: restGranthiSingh.lastModifiedDate ? dayjs(restGranthiSingh.lastModifiedDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class GranthiSinghService extends GranthiSinghsService {
  protected readonly http = inject(HttpClient);

  create(granthiSingh: NewGranthiSingh): Observable<IGranthiSingh> {
    const copy = this.convertValueFromClient(granthiSingh);
    return this.http.post<RestGranthiSingh>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(granthiSingh: IGranthiSingh): Observable<IGranthiSingh> {
    const copy = this.convertValueFromClient(granthiSingh);
    return this.http
      .put<RestGranthiSingh>(`${this.resourceUrl}/${encodeURIComponent(this.getGranthiSinghIdentifier(granthiSingh))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(granthiSingh: PartialUpdateGranthiSingh): Observable<IGranthiSingh> {
    const copy = this.convertValueFromClient(granthiSingh);
    return this.http
      .patch<RestGranthiSingh>(`${this.resourceUrl}/${encodeURIComponent(this.getGranthiSinghIdentifier(granthiSingh))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IGranthiSingh> {
    return this.http
      .get<RestGranthiSingh>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IGranthiSingh[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestGranthiSingh[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getGranthiSinghIdentifier(granthiSingh: Pick<IGranthiSingh, 'id'>): number {
    return granthiSingh.id;
  }

  compareGranthiSingh(o1: Pick<IGranthiSingh, 'id'> | null, o2: Pick<IGranthiSingh, 'id'> | null): boolean {
    return o1 && o2 ? this.getGranthiSinghIdentifier(o1) === this.getGranthiSinghIdentifier(o2) : o1 === o2;
  }

  addGranthiSinghToCollectionIfMissing<Type extends Pick<IGranthiSingh, 'id'>>(
    granthiSinghCollection: Type[],
    ...granthiSinghsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const granthiSinghs: Type[] = granthiSinghsToCheck.filter(isPresent);
    if (granthiSinghs.length > 0) {
      const granthiSinghCollectionIdentifiers = granthiSinghCollection.map(granthiSinghItem =>
        this.getGranthiSinghIdentifier(granthiSinghItem),
      );
      const granthiSinghsToAdd = granthiSinghs.filter(granthiSinghItem => {
        const granthiSinghIdentifier = this.getGranthiSinghIdentifier(granthiSinghItem);
        if (granthiSinghCollectionIdentifiers.includes(granthiSinghIdentifier)) {
          return false;
        }
        granthiSinghCollectionIdentifiers.push(granthiSinghIdentifier);
        return true;
      });
      return [...granthiSinghsToAdd, ...granthiSinghCollection];
    }
    return granthiSinghCollection;
  }

  protected convertValueFromClient<T extends IGranthiSingh | NewGranthiSingh | PartialUpdateGranthiSingh>(granthiSingh: T): RestOf<T> {
    return {
      ...granthiSingh,
      createdDate: granthiSingh.createdDate?.toJSON() ?? null,
      lastModifiedDate: granthiSingh.lastModifiedDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestGranthiSingh): IGranthiSingh {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestGranthiSingh[]): IGranthiSingh[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
