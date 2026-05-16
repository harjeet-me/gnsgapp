import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IAnandKarajBooking, NewAnandKarajBooking } from '../anand-karaj-booking.model';

export type PartialUpdateAnandKarajBooking = Partial<IAnandKarajBooking> & Pick<IAnandKarajBooking, 'id'>;

type RestOf<T extends IAnandKarajBooking | NewAnandKarajBooking> = Omit<
  T,
  'anandKarajDate' | 'startTime' | 'endTime' | 'createdDate' | 'lastModifiedDate'
> & {
  anandKarajDate?: string | null;
  startTime?: string | null;
  endTime?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

export type RestAnandKarajBooking = RestOf<IAnandKarajBooking>;

export type NewRestAnandKarajBooking = RestOf<NewAnandKarajBooking>;

export type PartialUpdateRestAnandKarajBooking = RestOf<PartialUpdateAnandKarajBooking>;

@Injectable()
export class AnandKarajBookingsService {
  readonly anandKarajBookingsParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly anandKarajBookingsResource = httpResource<RestAnandKarajBooking[]>(() => {
    const params = this.anandKarajBookingsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of anandKarajBooking that have been fetched. It is updated when the anandKarajBookingsResource emits a new value.
   * In case of error while fetching the anandKarajBookings, the signal is set to an empty array.
   */
  readonly anandKarajBookings = computed(() =>
    (this.anandKarajBookingsResource.hasValue() ? this.anandKarajBookingsResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/anand-karaj-bookings');

  protected convertValueFromServer(restAnandKarajBooking: RestAnandKarajBooking): IAnandKarajBooking {
    return {
      ...restAnandKarajBooking,
      anandKarajDate: restAnandKarajBooking.anandKarajDate ? dayjs(restAnandKarajBooking.anandKarajDate) : undefined,
      startTime: restAnandKarajBooking.startTime ? dayjs(restAnandKarajBooking.startTime) : undefined,
      endTime: restAnandKarajBooking.endTime ? dayjs(restAnandKarajBooking.endTime) : undefined,
      createdDate: restAnandKarajBooking.createdDate ? dayjs(restAnandKarajBooking.createdDate) : undefined,
      lastModifiedDate: restAnandKarajBooking.lastModifiedDate ? dayjs(restAnandKarajBooking.lastModifiedDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class AnandKarajBookingService extends AnandKarajBookingsService {
  protected readonly http = inject(HttpClient);

  create(anandKarajBooking: NewAnandKarajBooking): Observable<IAnandKarajBooking> {
    const copy = this.convertValueFromClient(anandKarajBooking);
    return this.http.post<RestAnandKarajBooking>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(anandKarajBooking: IAnandKarajBooking): Observable<IAnandKarajBooking> {
    const copy = this.convertValueFromClient(anandKarajBooking);
    return this.http
      .put<RestAnandKarajBooking>(`${this.resourceUrl}/${encodeURIComponent(this.getAnandKarajBookingIdentifier(anandKarajBooking))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(anandKarajBooking: PartialUpdateAnandKarajBooking): Observable<IAnandKarajBooking> {
    const copy = this.convertValueFromClient(anandKarajBooking);
    return this.http
      .patch<RestAnandKarajBooking>(
        `${this.resourceUrl}/${encodeURIComponent(this.getAnandKarajBookingIdentifier(anandKarajBooking))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAnandKarajBooking> {
    return this.http
      .get<RestAnandKarajBooking>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAnandKarajBooking[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAnandKarajBooking[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAnandKarajBookingIdentifier(anandKarajBooking: Pick<IAnandKarajBooking, 'id'>): number {
    return anandKarajBooking.id;
  }

  compareAnandKarajBooking(o1: Pick<IAnandKarajBooking, 'id'> | null, o2: Pick<IAnandKarajBooking, 'id'> | null): boolean {
    return o1 && o2 ? this.getAnandKarajBookingIdentifier(o1) === this.getAnandKarajBookingIdentifier(o2) : o1 === o2;
  }

  addAnandKarajBookingToCollectionIfMissing<Type extends Pick<IAnandKarajBooking, 'id'>>(
    anandKarajBookingCollection: Type[],
    ...anandKarajBookingsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const anandKarajBookings: Type[] = anandKarajBookingsToCheck.filter(isPresent);
    if (anandKarajBookings.length > 0) {
      const anandKarajBookingCollectionIdentifiers = anandKarajBookingCollection.map(anandKarajBookingItem =>
        this.getAnandKarajBookingIdentifier(anandKarajBookingItem),
      );
      const anandKarajBookingsToAdd = anandKarajBookings.filter(anandKarajBookingItem => {
        const anandKarajBookingIdentifier = this.getAnandKarajBookingIdentifier(anandKarajBookingItem);
        if (anandKarajBookingCollectionIdentifiers.includes(anandKarajBookingIdentifier)) {
          return false;
        }
        anandKarajBookingCollectionIdentifiers.push(anandKarajBookingIdentifier);
        return true;
      });
      return [...anandKarajBookingsToAdd, ...anandKarajBookingCollection];
    }
    return anandKarajBookingCollection;
  }

  protected convertValueFromClient<T extends IAnandKarajBooking | NewAnandKarajBooking | PartialUpdateAnandKarajBooking>(
    anandKarajBooking: T,
  ): RestOf<T> {
    return {
      ...anandKarajBooking,
      anandKarajDate: anandKarajBooking.anandKarajDate?.format(DATE_FORMAT) ?? null,
      startTime: anandKarajBooking.startTime?.toJSON() ?? null,
      endTime: anandKarajBooking.endTime?.toJSON() ?? null,
      createdDate: anandKarajBooking.createdDate?.toJSON() ?? null,
      lastModifiedDate: anandKarajBooking.lastModifiedDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAnandKarajBooking): IAnandKarajBooking {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAnandKarajBooking[]): IAnandKarajBooking[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
