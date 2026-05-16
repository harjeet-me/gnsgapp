import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IMediaArchive, NewMediaArchive } from '../media-archive.model';

export type PartialUpdateMediaArchive = Partial<IMediaArchive> & Pick<IMediaArchive, 'id'>;

type RestOf<T extends IMediaArchive | NewMediaArchive> = Omit<T, 'mediaDate' | 'createdDate'> & {
  mediaDate?: string | null;
  createdDate?: string | null;
};

export type RestMediaArchive = RestOf<IMediaArchive>;

export type NewRestMediaArchive = RestOf<NewMediaArchive>;

export type PartialUpdateRestMediaArchive = RestOf<PartialUpdateMediaArchive>;

@Injectable()
export class MediaArchivesService {
  readonly mediaArchivesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly mediaArchivesResource = httpResource<RestMediaArchive[]>(() => {
    const params = this.mediaArchivesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of mediaArchive that have been fetched. It is updated when the mediaArchivesResource emits a new value.
   * In case of error while fetching the mediaArchives, the signal is set to an empty array.
   */
  readonly mediaArchives = computed(() =>
    (this.mediaArchivesResource.hasValue() ? this.mediaArchivesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/media-archives');

  protected convertValueFromServer(restMediaArchive: RestMediaArchive): IMediaArchive {
    return {
      ...restMediaArchive,
      mediaDate: restMediaArchive.mediaDate ? dayjs(restMediaArchive.mediaDate) : undefined,
      createdDate: restMediaArchive.createdDate ? dayjs(restMediaArchive.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class MediaArchiveService extends MediaArchivesService {
  protected readonly http = inject(HttpClient);

  create(mediaArchive: NewMediaArchive): Observable<IMediaArchive> {
    const copy = this.convertValueFromClient(mediaArchive);
    return this.http.post<RestMediaArchive>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(mediaArchive: IMediaArchive): Observable<IMediaArchive> {
    const copy = this.convertValueFromClient(mediaArchive);
    return this.http
      .put<RestMediaArchive>(`${this.resourceUrl}/${encodeURIComponent(this.getMediaArchiveIdentifier(mediaArchive))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(mediaArchive: PartialUpdateMediaArchive): Observable<IMediaArchive> {
    const copy = this.convertValueFromClient(mediaArchive);
    return this.http
      .patch<RestMediaArchive>(`${this.resourceUrl}/${encodeURIComponent(this.getMediaArchiveIdentifier(mediaArchive))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IMediaArchive> {
    return this.http
      .get<RestMediaArchive>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IMediaArchive[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMediaArchive[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getMediaArchiveIdentifier(mediaArchive: Pick<IMediaArchive, 'id'>): number {
    return mediaArchive.id;
  }

  compareMediaArchive(o1: Pick<IMediaArchive, 'id'> | null, o2: Pick<IMediaArchive, 'id'> | null): boolean {
    return o1 && o2 ? this.getMediaArchiveIdentifier(o1) === this.getMediaArchiveIdentifier(o2) : o1 === o2;
  }

  addMediaArchiveToCollectionIfMissing<Type extends Pick<IMediaArchive, 'id'>>(
    mediaArchiveCollection: Type[],
    ...mediaArchivesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const mediaArchives: Type[] = mediaArchivesToCheck.filter(isPresent);
    if (mediaArchives.length > 0) {
      const mediaArchiveCollectionIdentifiers = mediaArchiveCollection.map(mediaArchiveItem =>
        this.getMediaArchiveIdentifier(mediaArchiveItem),
      );
      const mediaArchivesToAdd = mediaArchives.filter(mediaArchiveItem => {
        const mediaArchiveIdentifier = this.getMediaArchiveIdentifier(mediaArchiveItem);
        if (mediaArchiveCollectionIdentifiers.includes(mediaArchiveIdentifier)) {
          return false;
        }
        mediaArchiveCollectionIdentifiers.push(mediaArchiveIdentifier);
        return true;
      });
      return [...mediaArchivesToAdd, ...mediaArchiveCollection];
    }
    return mediaArchiveCollection;
  }

  protected convertValueFromClient<T extends IMediaArchive | NewMediaArchive | PartialUpdateMediaArchive>(mediaArchive: T): RestOf<T> {
    return {
      ...mediaArchive,
      mediaDate: mediaArchive.mediaDate?.format(DATE_FORMAT) ?? null,
      createdDate: mediaArchive.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestMediaArchive): IMediaArchive {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestMediaArchive[]): IMediaArchive[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
