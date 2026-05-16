import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IGranthiPortalPreference, NewGranthiPortalPreference } from '../granthi-portal-preference.model';

export type PartialUpdateGranthiPortalPreference = Partial<IGranthiPortalPreference> & Pick<IGranthiPortalPreference, 'id'>;

@Injectable()
export class GranthiPortalPreferencesService {
  readonly granthiPortalPreferencesParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly granthiPortalPreferencesResource = httpResource<IGranthiPortalPreference[]>(() => {
    const params = this.granthiPortalPreferencesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of granthiPortalPreference that have been fetched. It is updated when the granthiPortalPreferencesResource emits a new value.
   * In case of error while fetching the granthiPortalPreferences, the signal is set to an empty array.
   */
  readonly granthiPortalPreferences = computed(() =>
    this.granthiPortalPreferencesResource.hasValue() ? this.granthiPortalPreferencesResource.value() : [],
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/granthi-portal-preferences');
}

@Injectable({ providedIn: 'root' })
export class GranthiPortalPreferenceService extends GranthiPortalPreferencesService {
  protected readonly http = inject(HttpClient);

  create(granthiPortalPreference: NewGranthiPortalPreference): Observable<IGranthiPortalPreference> {
    return this.http.post<IGranthiPortalPreference>(this.resourceUrl, granthiPortalPreference);
  }

  update(granthiPortalPreference: IGranthiPortalPreference): Observable<IGranthiPortalPreference> {
    return this.http.put<IGranthiPortalPreference>(
      `${this.resourceUrl}/${encodeURIComponent(this.getGranthiPortalPreferenceIdentifier(granthiPortalPreference))}`,
      granthiPortalPreference,
    );
  }

  partialUpdate(granthiPortalPreference: PartialUpdateGranthiPortalPreference): Observable<IGranthiPortalPreference> {
    return this.http.patch<IGranthiPortalPreference>(
      `${this.resourceUrl}/${encodeURIComponent(this.getGranthiPortalPreferenceIdentifier(granthiPortalPreference))}`,
      granthiPortalPreference,
    );
  }

  find(id: number): Observable<IGranthiPortalPreference> {
    return this.http.get<IGranthiPortalPreference>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  query(req?: any): Observable<HttpResponse<IGranthiPortalPreference[]>> {
    const options = createRequestOption(req);
    return this.http.get<IGranthiPortalPreference[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getGranthiPortalPreferenceIdentifier(granthiPortalPreference: Pick<IGranthiPortalPreference, 'id'>): number {
    return granthiPortalPreference.id;
  }

  compareGranthiPortalPreference(
    o1: Pick<IGranthiPortalPreference, 'id'> | null,
    o2: Pick<IGranthiPortalPreference, 'id'> | null,
  ): boolean {
    return o1 && o2 ? this.getGranthiPortalPreferenceIdentifier(o1) === this.getGranthiPortalPreferenceIdentifier(o2) : o1 === o2;
  }

  addGranthiPortalPreferenceToCollectionIfMissing<Type extends Pick<IGranthiPortalPreference, 'id'>>(
    granthiPortalPreferenceCollection: Type[],
    ...granthiPortalPreferencesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const granthiPortalPreferences: Type[] = granthiPortalPreferencesToCheck.filter(isPresent);
    if (granthiPortalPreferences.length > 0) {
      const granthiPortalPreferenceCollectionIdentifiers = granthiPortalPreferenceCollection.map(granthiPortalPreferenceItem =>
        this.getGranthiPortalPreferenceIdentifier(granthiPortalPreferenceItem),
      );
      const granthiPortalPreferencesToAdd = granthiPortalPreferences.filter(granthiPortalPreferenceItem => {
        const granthiPortalPreferenceIdentifier = this.getGranthiPortalPreferenceIdentifier(granthiPortalPreferenceItem);
        if (granthiPortalPreferenceCollectionIdentifiers.includes(granthiPortalPreferenceIdentifier)) {
          return false;
        }
        granthiPortalPreferenceCollectionIdentifiers.push(granthiPortalPreferenceIdentifier);
        return true;
      });
      return [...granthiPortalPreferencesToAdd, ...granthiPortalPreferenceCollection];
    }
    return granthiPortalPreferenceCollection;
  }
}
