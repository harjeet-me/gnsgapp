import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IProgramListReport, NewProgramListReport } from '../program-list-report.model';

export type PartialUpdateProgramListReport = Partial<IProgramListReport> & Pick<IProgramListReport, 'id'>;

type RestOf<T extends IProgramListReport | NewProgramListReport> = Omit<T, 'periodStartDate' | 'periodEndDate' | 'generatedAt'> & {
  periodStartDate?: string | null;
  periodEndDate?: string | null;
  generatedAt?: string | null;
};

export type RestProgramListReport = RestOf<IProgramListReport>;

export type NewRestProgramListReport = RestOf<NewProgramListReport>;

export type PartialUpdateRestProgramListReport = RestOf<PartialUpdateProgramListReport>;

@Injectable()
export class ProgramListReportsService {
  readonly programListReportsParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly programListReportsResource = httpResource<RestProgramListReport[]>(() => {
    const params = this.programListReportsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of programListReport that have been fetched. It is updated when the programListReportsResource emits a new value.
   * In case of error while fetching the programListReports, the signal is set to an empty array.
   */
  readonly programListReports = computed(() =>
    (this.programListReportsResource.hasValue() ? this.programListReportsResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/program-list-reports');

  protected convertValueFromServer(restProgramListReport: RestProgramListReport): IProgramListReport {
    return {
      ...restProgramListReport,
      periodStartDate: restProgramListReport.periodStartDate ? dayjs(restProgramListReport.periodStartDate) : undefined,
      periodEndDate: restProgramListReport.periodEndDate ? dayjs(restProgramListReport.periodEndDate) : undefined,
      generatedAt: restProgramListReport.generatedAt ? dayjs(restProgramListReport.generatedAt) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class ProgramListReportService extends ProgramListReportsService {
  protected readonly http = inject(HttpClient);

  create(programListReport: NewProgramListReport): Observable<IProgramListReport> {
    const copy = this.convertValueFromClient(programListReport);
    return this.http.post<RestProgramListReport>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(programListReport: IProgramListReport): Observable<IProgramListReport> {
    const copy = this.convertValueFromClient(programListReport);
    return this.http
      .put<RestProgramListReport>(`${this.resourceUrl}/${encodeURIComponent(this.getProgramListReportIdentifier(programListReport))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(programListReport: PartialUpdateProgramListReport): Observable<IProgramListReport> {
    const copy = this.convertValueFromClient(programListReport);
    return this.http
      .patch<RestProgramListReport>(
        `${this.resourceUrl}/${encodeURIComponent(this.getProgramListReportIdentifier(programListReport))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IProgramListReport> {
    return this.http
      .get<RestProgramListReport>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IProgramListReport[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestProgramListReport[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getProgramListReportIdentifier(programListReport: Pick<IProgramListReport, 'id'>): number {
    return programListReport.id;
  }

  compareProgramListReport(o1: Pick<IProgramListReport, 'id'> | null, o2: Pick<IProgramListReport, 'id'> | null): boolean {
    return o1 && o2 ? this.getProgramListReportIdentifier(o1) === this.getProgramListReportIdentifier(o2) : o1 === o2;
  }

  addProgramListReportToCollectionIfMissing<Type extends Pick<IProgramListReport, 'id'>>(
    programListReportCollection: Type[],
    ...programListReportsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const programListReports: Type[] = programListReportsToCheck.filter(isPresent);
    if (programListReports.length > 0) {
      const programListReportCollectionIdentifiers = programListReportCollection.map(programListReportItem =>
        this.getProgramListReportIdentifier(programListReportItem),
      );
      const programListReportsToAdd = programListReports.filter(programListReportItem => {
        const programListReportIdentifier = this.getProgramListReportIdentifier(programListReportItem);
        if (programListReportCollectionIdentifiers.includes(programListReportIdentifier)) {
          return false;
        }
        programListReportCollectionIdentifiers.push(programListReportIdentifier);
        return true;
      });
      return [...programListReportsToAdd, ...programListReportCollection];
    }
    return programListReportCollection;
  }

  protected convertValueFromClient<T extends IProgramListReport | NewProgramListReport | PartialUpdateProgramListReport>(
    programListReport: T,
  ): RestOf<T> {
    return {
      ...programListReport,
      periodStartDate: programListReport.periodStartDate?.format(DATE_FORMAT) ?? null,
      periodEndDate: programListReport.periodEndDate?.format(DATE_FORMAT) ?? null,
      generatedAt: programListReport.generatedAt?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestProgramListReport): IProgramListReport {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestProgramListReport[]): IProgramListReport[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
