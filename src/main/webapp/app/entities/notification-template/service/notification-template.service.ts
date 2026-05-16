import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { INotificationTemplate, NewNotificationTemplate } from '../notification-template.model';

export type PartialUpdateNotificationTemplate = Partial<INotificationTemplate> & Pick<INotificationTemplate, 'id'>;

type RestOf<T extends INotificationTemplate | NewNotificationTemplate> = Omit<T, 'createdDate'> & {
  createdDate?: string | null;
};

export type RestNotificationTemplate = RestOf<INotificationTemplate>;

export type NewRestNotificationTemplate = RestOf<NewNotificationTemplate>;

export type PartialUpdateRestNotificationTemplate = RestOf<PartialUpdateNotificationTemplate>;

@Injectable()
export class NotificationTemplatesService {
  readonly notificationTemplatesParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly notificationTemplatesResource = httpResource<RestNotificationTemplate[]>(() => {
    const params = this.notificationTemplatesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of notificationTemplate that have been fetched. It is updated when the notificationTemplatesResource emits a new value.
   * In case of error while fetching the notificationTemplates, the signal is set to an empty array.
   */
  readonly notificationTemplates = computed(() =>
    (this.notificationTemplatesResource.hasValue() ? this.notificationTemplatesResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/notification-templates');

  protected convertValueFromServer(restNotificationTemplate: RestNotificationTemplate): INotificationTemplate {
    return {
      ...restNotificationTemplate,
      createdDate: restNotificationTemplate.createdDate ? dayjs(restNotificationTemplate.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class NotificationTemplateService extends NotificationTemplatesService {
  protected readonly http = inject(HttpClient);

  create(notificationTemplate: NewNotificationTemplate): Observable<INotificationTemplate> {
    const copy = this.convertValueFromClient(notificationTemplate);
    return this.http.post<RestNotificationTemplate>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(notificationTemplate: INotificationTemplate): Observable<INotificationTemplate> {
    const copy = this.convertValueFromClient(notificationTemplate);
    return this.http
      .put<RestNotificationTemplate>(
        `${this.resourceUrl}/${encodeURIComponent(this.getNotificationTemplateIdentifier(notificationTemplate))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(notificationTemplate: PartialUpdateNotificationTemplate): Observable<INotificationTemplate> {
    const copy = this.convertValueFromClient(notificationTemplate);
    return this.http
      .patch<RestNotificationTemplate>(
        `${this.resourceUrl}/${encodeURIComponent(this.getNotificationTemplateIdentifier(notificationTemplate))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<INotificationTemplate> {
    return this.http
      .get<RestNotificationTemplate>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<INotificationTemplate[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestNotificationTemplate[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getNotificationTemplateIdentifier(notificationTemplate: Pick<INotificationTemplate, 'id'>): number {
    return notificationTemplate.id;
  }

  compareNotificationTemplate(o1: Pick<INotificationTemplate, 'id'> | null, o2: Pick<INotificationTemplate, 'id'> | null): boolean {
    return o1 && o2 ? this.getNotificationTemplateIdentifier(o1) === this.getNotificationTemplateIdentifier(o2) : o1 === o2;
  }

  addNotificationTemplateToCollectionIfMissing<Type extends Pick<INotificationTemplate, 'id'>>(
    notificationTemplateCollection: Type[],
    ...notificationTemplatesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const notificationTemplates: Type[] = notificationTemplatesToCheck.filter(isPresent);
    if (notificationTemplates.length > 0) {
      const notificationTemplateCollectionIdentifiers = notificationTemplateCollection.map(notificationTemplateItem =>
        this.getNotificationTemplateIdentifier(notificationTemplateItem),
      );
      const notificationTemplatesToAdd = notificationTemplates.filter(notificationTemplateItem => {
        const notificationTemplateIdentifier = this.getNotificationTemplateIdentifier(notificationTemplateItem);
        if (notificationTemplateCollectionIdentifiers.includes(notificationTemplateIdentifier)) {
          return false;
        }
        notificationTemplateCollectionIdentifiers.push(notificationTemplateIdentifier);
        return true;
      });
      return [...notificationTemplatesToAdd, ...notificationTemplateCollection];
    }
    return notificationTemplateCollection;
  }

  protected convertValueFromClient<T extends INotificationTemplate | NewNotificationTemplate | PartialUpdateNotificationTemplate>(
    notificationTemplate: T,
  ): RestOf<T> {
    return {
      ...notificationTemplate,
      createdDate: notificationTemplate.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestNotificationTemplate): INotificationTemplate {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestNotificationTemplate[]): INotificationTemplate[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
