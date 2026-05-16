import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IRecurringProgram, NewRecurringProgram } from '../recurring-program.model';

export type PartialUpdateRecurringProgram = Partial<IRecurringProgram> & Pick<IRecurringProgram, 'id'>;

type RestOf<T extends IRecurringProgram | NewRecurringProgram> = Omit<T, 'startDate' | 'endDate' | 'nextRunDate' | 'createdDate'> & {
  startDate?: string | null;
  endDate?: string | null;
  nextRunDate?: string | null;
  createdDate?: string | null;
};

export type RestRecurringProgram = RestOf<IRecurringProgram>;

export type NewRestRecurringProgram = RestOf<NewRecurringProgram>;

export type PartialUpdateRestRecurringProgram = RestOf<PartialUpdateRecurringProgram>;

@Injectable()
export class RecurringProgramsService {
  readonly recurringProgramsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly recurringProgramsResource = httpResource<RestRecurringProgram[]>(() => {
    const params = this.recurringProgramsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of recurringProgram that have been fetched. It is updated when the recurringProgramsResource emits a new value.
   * In case of error while fetching the recurringPrograms, the signal is set to an empty array.
   */
  readonly recurringPrograms = computed(() =>
    (this.recurringProgramsResource.hasValue() ? this.recurringProgramsResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/recurring-programs');

  protected convertValueFromServer(restRecurringProgram: RestRecurringProgram): IRecurringProgram {
    return {
      ...restRecurringProgram,
      startDate: restRecurringProgram.startDate ? dayjs(restRecurringProgram.startDate) : undefined,
      endDate: restRecurringProgram.endDate ? dayjs(restRecurringProgram.endDate) : undefined,
      nextRunDate: restRecurringProgram.nextRunDate ? dayjs(restRecurringProgram.nextRunDate) : undefined,
      createdDate: restRecurringProgram.createdDate ? dayjs(restRecurringProgram.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class RecurringProgramService extends RecurringProgramsService {
  protected readonly http = inject(HttpClient);

  create(recurringProgram: NewRecurringProgram): Observable<IRecurringProgram> {
    const copy = this.convertValueFromClient(recurringProgram);
    return this.http.post<RestRecurringProgram>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(recurringProgram: IRecurringProgram): Observable<IRecurringProgram> {
    const copy = this.convertValueFromClient(recurringProgram);
    return this.http
      .put<RestRecurringProgram>(`${this.resourceUrl}/${encodeURIComponent(this.getRecurringProgramIdentifier(recurringProgram))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(recurringProgram: PartialUpdateRecurringProgram): Observable<IRecurringProgram> {
    const copy = this.convertValueFromClient(recurringProgram);
    return this.http
      .patch<RestRecurringProgram>(`${this.resourceUrl}/${encodeURIComponent(this.getRecurringProgramIdentifier(recurringProgram))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IRecurringProgram> {
    return this.http
      .get<RestRecurringProgram>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IRecurringProgram[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRecurringProgram[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getRecurringProgramIdentifier(recurringProgram: Pick<IRecurringProgram, 'id'>): number {
    return recurringProgram.id;
  }

  compareRecurringProgram(o1: Pick<IRecurringProgram, 'id'> | null, o2: Pick<IRecurringProgram, 'id'> | null): boolean {
    return o1 && o2 ? this.getRecurringProgramIdentifier(o1) === this.getRecurringProgramIdentifier(o2) : o1 === o2;
  }

  addRecurringProgramToCollectionIfMissing<Type extends Pick<IRecurringProgram, 'id'>>(
    recurringProgramCollection: Type[],
    ...recurringProgramsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const recurringPrograms: Type[] = recurringProgramsToCheck.filter(isPresent);
    if (recurringPrograms.length > 0) {
      const recurringProgramCollectionIdentifiers = recurringProgramCollection.map(recurringProgramItem =>
        this.getRecurringProgramIdentifier(recurringProgramItem),
      );
      const recurringProgramsToAdd = recurringPrograms.filter(recurringProgramItem => {
        const recurringProgramIdentifier = this.getRecurringProgramIdentifier(recurringProgramItem);
        if (recurringProgramCollectionIdentifiers.includes(recurringProgramIdentifier)) {
          return false;
        }
        recurringProgramCollectionIdentifiers.push(recurringProgramIdentifier);
        return true;
      });
      return [...recurringProgramsToAdd, ...recurringProgramCollection];
    }
    return recurringProgramCollection;
  }

  protected convertValueFromClient<T extends IRecurringProgram | NewRecurringProgram | PartialUpdateRecurringProgram>(
    recurringProgram: T,
  ): RestOf<T> {
    return {
      ...recurringProgram,
      startDate: recurringProgram.startDate?.format(DATE_FORMAT) ?? null,
      endDate: recurringProgram.endDate?.format(DATE_FORMAT) ?? null,
      nextRunDate: recurringProgram.nextRunDate?.format(DATE_FORMAT) ?? null,
      createdDate: recurringProgram.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestRecurringProgram): IRecurringProgram {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestRecurringProgram[]): IRecurringProgram[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
