import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IAnnouncement, NewAnnouncement } from '../announcement.model';

export type PartialUpdateAnnouncement = Partial<IAnnouncement> & Pick<IAnnouncement, 'id'>;

type RestOf<T extends IAnnouncement | NewAnnouncement> = Omit<T, 'announcementDate' | 'publishAt' | 'expireAt' | 'createdDate'> & {
  announcementDate?: string | null;
  publishAt?: string | null;
  expireAt?: string | null;
  createdDate?: string | null;
};

export type RestAnnouncement = RestOf<IAnnouncement>;

export type NewRestAnnouncement = RestOf<NewAnnouncement>;

export type PartialUpdateRestAnnouncement = RestOf<PartialUpdateAnnouncement>;

@Injectable()
export class AnnouncementsService {
  readonly announcementsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly announcementsResource = httpResource<RestAnnouncement[]>(() => {
    const params = this.announcementsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of announcement that have been fetched. It is updated when the announcementsResource emits a new value.
   * In case of error while fetching the announcements, the signal is set to an empty array.
   */
  readonly announcements = computed(() =>
    (this.announcementsResource.hasValue() ? this.announcementsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/announcements');

  protected convertValueFromServer(restAnnouncement: RestAnnouncement): IAnnouncement {
    return {
      ...restAnnouncement,
      announcementDate: restAnnouncement.announcementDate ? dayjs(restAnnouncement.announcementDate) : undefined,
      publishAt: restAnnouncement.publishAt ? dayjs(restAnnouncement.publishAt) : undefined,
      expireAt: restAnnouncement.expireAt ? dayjs(restAnnouncement.expireAt) : undefined,
      createdDate: restAnnouncement.createdDate ? dayjs(restAnnouncement.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class AnnouncementService extends AnnouncementsService {
  protected readonly http = inject(HttpClient);

  create(announcement: NewAnnouncement): Observable<IAnnouncement> {
    const copy = this.convertValueFromClient(announcement);
    return this.http.post<RestAnnouncement>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(announcement: IAnnouncement): Observable<IAnnouncement> {
    const copy = this.convertValueFromClient(announcement);
    return this.http
      .put<RestAnnouncement>(`${this.resourceUrl}/${encodeURIComponent(this.getAnnouncementIdentifier(announcement))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(announcement: PartialUpdateAnnouncement): Observable<IAnnouncement> {
    const copy = this.convertValueFromClient(announcement);
    return this.http
      .patch<RestAnnouncement>(`${this.resourceUrl}/${encodeURIComponent(this.getAnnouncementIdentifier(announcement))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAnnouncement> {
    return this.http
      .get<RestAnnouncement>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAnnouncement[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAnnouncement[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAnnouncementIdentifier(announcement: Pick<IAnnouncement, 'id'>): number {
    return announcement.id;
  }

  compareAnnouncement(o1: Pick<IAnnouncement, 'id'> | null, o2: Pick<IAnnouncement, 'id'> | null): boolean {
    return o1 && o2 ? this.getAnnouncementIdentifier(o1) === this.getAnnouncementIdentifier(o2) : o1 === o2;
  }

  addAnnouncementToCollectionIfMissing<Type extends Pick<IAnnouncement, 'id'>>(
    announcementCollection: Type[],
    ...announcementsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const announcements: Type[] = announcementsToCheck.filter(isPresent);
    if (announcements.length > 0) {
      const announcementCollectionIdentifiers = announcementCollection.map(announcementItem =>
        this.getAnnouncementIdentifier(announcementItem),
      );
      const announcementsToAdd = announcements.filter(announcementItem => {
        const announcementIdentifier = this.getAnnouncementIdentifier(announcementItem);
        if (announcementCollectionIdentifiers.includes(announcementIdentifier)) {
          return false;
        }
        announcementCollectionIdentifiers.push(announcementIdentifier);
        return true;
      });
      return [...announcementsToAdd, ...announcementCollection];
    }
    return announcementCollection;
  }

  protected convertValueFromClient<T extends IAnnouncement | NewAnnouncement | PartialUpdateAnnouncement>(announcement: T): RestOf<T> {
    return {
      ...announcement,
      announcementDate: announcement.announcementDate?.format(DATE_FORMAT) ?? null,
      publishAt: announcement.publishAt?.toJSON() ?? null,
      expireAt: announcement.expireAt?.toJSON() ?? null,
      createdDate: announcement.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAnnouncement): IAnnouncement {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAnnouncement[]): IAnnouncement[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
