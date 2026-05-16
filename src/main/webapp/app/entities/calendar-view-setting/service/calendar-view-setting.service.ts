import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { ICalendarViewSetting, NewCalendarViewSetting } from '../calendar-view-setting.model';

export type PartialUpdateCalendarViewSetting = Partial<ICalendarViewSetting> & Pick<ICalendarViewSetting, 'id'>;

type RestOf<T extends ICalendarViewSetting | NewCalendarViewSetting> = Omit<T, 'createdDate'> & {
  createdDate?: string | null;
};

export type RestCalendarViewSetting = RestOf<ICalendarViewSetting>;

export type NewRestCalendarViewSetting = RestOf<NewCalendarViewSetting>;

export type PartialUpdateRestCalendarViewSetting = RestOf<PartialUpdateCalendarViewSetting>;

@Injectable()
export class CalendarViewSettingsService {
  readonly calendarViewSettingsParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly calendarViewSettingsResource = httpResource<RestCalendarViewSetting[]>(() => {
    const params = this.calendarViewSettingsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of calendarViewSetting that have been fetched. It is updated when the calendarViewSettingsResource emits a new value.
   * In case of error while fetching the calendarViewSettings, the signal is set to an empty array.
   */
  readonly calendarViewSettings = computed(() =>
    (this.calendarViewSettingsResource.hasValue() ? this.calendarViewSettingsResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/calendar-view-settings');

  protected convertValueFromServer(restCalendarViewSetting: RestCalendarViewSetting): ICalendarViewSetting {
    return {
      ...restCalendarViewSetting,
      createdDate: restCalendarViewSetting.createdDate ? dayjs(restCalendarViewSetting.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class CalendarViewSettingService extends CalendarViewSettingsService {
  protected readonly http = inject(HttpClient);

  create(calendarViewSetting: NewCalendarViewSetting): Observable<ICalendarViewSetting> {
    const copy = this.convertValueFromClient(calendarViewSetting);
    return this.http.post<RestCalendarViewSetting>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(calendarViewSetting: ICalendarViewSetting): Observable<ICalendarViewSetting> {
    const copy = this.convertValueFromClient(calendarViewSetting);
    return this.http
      .put<RestCalendarViewSetting>(
        `${this.resourceUrl}/${encodeURIComponent(this.getCalendarViewSettingIdentifier(calendarViewSetting))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(calendarViewSetting: PartialUpdateCalendarViewSetting): Observable<ICalendarViewSetting> {
    const copy = this.convertValueFromClient(calendarViewSetting);
    return this.http
      .patch<RestCalendarViewSetting>(
        `${this.resourceUrl}/${encodeURIComponent(this.getCalendarViewSettingIdentifier(calendarViewSetting))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ICalendarViewSetting> {
    return this.http
      .get<RestCalendarViewSetting>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ICalendarViewSetting[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestCalendarViewSetting[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getCalendarViewSettingIdentifier(calendarViewSetting: Pick<ICalendarViewSetting, 'id'>): number {
    return calendarViewSetting.id;
  }

  compareCalendarViewSetting(o1: Pick<ICalendarViewSetting, 'id'> | null, o2: Pick<ICalendarViewSetting, 'id'> | null): boolean {
    return o1 && o2 ? this.getCalendarViewSettingIdentifier(o1) === this.getCalendarViewSettingIdentifier(o2) : o1 === o2;
  }

  addCalendarViewSettingToCollectionIfMissing<Type extends Pick<ICalendarViewSetting, 'id'>>(
    calendarViewSettingCollection: Type[],
    ...calendarViewSettingsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const calendarViewSettings: Type[] = calendarViewSettingsToCheck.filter(isPresent);
    if (calendarViewSettings.length > 0) {
      const calendarViewSettingCollectionIdentifiers = calendarViewSettingCollection.map(calendarViewSettingItem =>
        this.getCalendarViewSettingIdentifier(calendarViewSettingItem),
      );
      const calendarViewSettingsToAdd = calendarViewSettings.filter(calendarViewSettingItem => {
        const calendarViewSettingIdentifier = this.getCalendarViewSettingIdentifier(calendarViewSettingItem);
        if (calendarViewSettingCollectionIdentifiers.includes(calendarViewSettingIdentifier)) {
          return false;
        }
        calendarViewSettingCollectionIdentifiers.push(calendarViewSettingIdentifier);
        return true;
      });
      return [...calendarViewSettingsToAdd, ...calendarViewSettingCollection];
    }
    return calendarViewSettingCollection;
  }

  protected convertValueFromClient<T extends ICalendarViewSetting | NewCalendarViewSetting | PartialUpdateCalendarViewSetting>(
    calendarViewSetting: T,
  ): RestOf<T> {
    return {
      ...calendarViewSetting,
      createdDate: calendarViewSetting.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestCalendarViewSetting): ICalendarViewSetting {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestCalendarViewSetting[]): ICalendarViewSetting[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
