import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IReportSnapshot, NewReportSnapshot } from '../report-snapshot.model';

export type PartialUpdateReportSnapshot = Partial<IReportSnapshot> & Pick<IReportSnapshot, 'id'>;

type RestOf<T extends IReportSnapshot | NewReportSnapshot> = Omit<T, 'periodStartDate' | 'periodEndDate' | 'generatedAt'> & {
  periodStartDate?: string | null;
  periodEndDate?: string | null;
  generatedAt?: string | null;
};

export type RestReportSnapshot = RestOf<IReportSnapshot>;

export type NewRestReportSnapshot = RestOf<NewReportSnapshot>;

export type PartialUpdateRestReportSnapshot = RestOf<PartialUpdateReportSnapshot>;

@Injectable()
export class ReportSnapshotsService {
  readonly reportSnapshotsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly reportSnapshotsResource = httpResource<RestReportSnapshot[]>(() => {
    const params = this.reportSnapshotsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of reportSnapshot that have been fetched. It is updated when the reportSnapshotsResource emits a new value.
   * In case of error while fetching the reportSnapshots, the signal is set to an empty array.
   */
  readonly reportSnapshots = computed(() =>
    (this.reportSnapshotsResource.hasValue() ? this.reportSnapshotsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/report-snapshots');

  protected convertValueFromServer(restReportSnapshot: RestReportSnapshot): IReportSnapshot {
    return {
      ...restReportSnapshot,
      periodStartDate: restReportSnapshot.periodStartDate ? dayjs(restReportSnapshot.periodStartDate) : undefined,
      periodEndDate: restReportSnapshot.periodEndDate ? dayjs(restReportSnapshot.periodEndDate) : undefined,
      generatedAt: restReportSnapshot.generatedAt ? dayjs(restReportSnapshot.generatedAt) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class ReportSnapshotService extends ReportSnapshotsService {
  protected readonly http = inject(HttpClient);

  create(reportSnapshot: NewReportSnapshot): Observable<IReportSnapshot> {
    const copy = this.convertValueFromClient(reportSnapshot);
    return this.http.post<RestReportSnapshot>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(reportSnapshot: IReportSnapshot): Observable<IReportSnapshot> {
    const copy = this.convertValueFromClient(reportSnapshot);
    return this.http
      .put<RestReportSnapshot>(`${this.resourceUrl}/${encodeURIComponent(this.getReportSnapshotIdentifier(reportSnapshot))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(reportSnapshot: PartialUpdateReportSnapshot): Observable<IReportSnapshot> {
    const copy = this.convertValueFromClient(reportSnapshot);
    return this.http
      .patch<RestReportSnapshot>(`${this.resourceUrl}/${encodeURIComponent(this.getReportSnapshotIdentifier(reportSnapshot))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IReportSnapshot> {
    return this.http
      .get<RestReportSnapshot>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IReportSnapshot[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestReportSnapshot[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getReportSnapshotIdentifier(reportSnapshot: Pick<IReportSnapshot, 'id'>): number {
    return reportSnapshot.id;
  }

  compareReportSnapshot(o1: Pick<IReportSnapshot, 'id'> | null, o2: Pick<IReportSnapshot, 'id'> | null): boolean {
    return o1 && o2 ? this.getReportSnapshotIdentifier(o1) === this.getReportSnapshotIdentifier(o2) : o1 === o2;
  }

  addReportSnapshotToCollectionIfMissing<Type extends Pick<IReportSnapshot, 'id'>>(
    reportSnapshotCollection: Type[],
    ...reportSnapshotsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const reportSnapshots: Type[] = reportSnapshotsToCheck.filter(isPresent);
    if (reportSnapshots.length > 0) {
      const reportSnapshotCollectionIdentifiers = reportSnapshotCollection.map(reportSnapshotItem =>
        this.getReportSnapshotIdentifier(reportSnapshotItem),
      );
      const reportSnapshotsToAdd = reportSnapshots.filter(reportSnapshotItem => {
        const reportSnapshotIdentifier = this.getReportSnapshotIdentifier(reportSnapshotItem);
        if (reportSnapshotCollectionIdentifiers.includes(reportSnapshotIdentifier)) {
          return false;
        }
        reportSnapshotCollectionIdentifiers.push(reportSnapshotIdentifier);
        return true;
      });
      return [...reportSnapshotsToAdd, ...reportSnapshotCollection];
    }
    return reportSnapshotCollection;
  }

  protected convertValueFromClient<T extends IReportSnapshot | NewReportSnapshot | PartialUpdateReportSnapshot>(
    reportSnapshot: T,
  ): RestOf<T> {
    return {
      ...reportSnapshot,
      periodStartDate: reportSnapshot.periodStartDate?.format(DATE_FORMAT) ?? null,
      periodEndDate: reportSnapshot.periodEndDate?.format(DATE_FORMAT) ?? null,
      generatedAt: reportSnapshot.generatedAt?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestReportSnapshot): IReportSnapshot {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestReportSnapshot[]): IReportSnapshot[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
