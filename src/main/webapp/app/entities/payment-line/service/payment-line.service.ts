import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IPaymentLine, NewPaymentLine } from '../payment-line.model';

export type PartialUpdatePaymentLine = Partial<IPaymentLine> & Pick<IPaymentLine, 'id'>;

type RestOf<T extends IPaymentLine | NewPaymentLine> = Omit<T, 'lineDate'> & {
  lineDate?: string | null;
};

export type RestPaymentLine = RestOf<IPaymentLine>;

export type NewRestPaymentLine = RestOf<NewPaymentLine>;

export type PartialUpdateRestPaymentLine = RestOf<PartialUpdatePaymentLine>;

@Injectable()
export class PaymentLinesService {
  readonly paymentLinesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly paymentLinesResource = httpResource<RestPaymentLine[]>(() => {
    const params = this.paymentLinesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of paymentLine that have been fetched. It is updated when the paymentLinesResource emits a new value.
   * In case of error while fetching the paymentLines, the signal is set to an empty array.
   */
  readonly paymentLines = computed(() =>
    (this.paymentLinesResource.hasValue() ? this.paymentLinesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/payment-lines');

  protected convertValueFromServer(restPaymentLine: RestPaymentLine): IPaymentLine {
    return {
      ...restPaymentLine,
      lineDate: restPaymentLine.lineDate ? dayjs(restPaymentLine.lineDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class PaymentLineService extends PaymentLinesService {
  protected readonly http = inject(HttpClient);

  create(paymentLine: NewPaymentLine): Observable<IPaymentLine> {
    const copy = this.convertValueFromClient(paymentLine);
    return this.http.post<RestPaymentLine>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(paymentLine: IPaymentLine): Observable<IPaymentLine> {
    const copy = this.convertValueFromClient(paymentLine);
    return this.http
      .put<RestPaymentLine>(`${this.resourceUrl}/${encodeURIComponent(this.getPaymentLineIdentifier(paymentLine))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(paymentLine: PartialUpdatePaymentLine): Observable<IPaymentLine> {
    const copy = this.convertValueFromClient(paymentLine);
    return this.http
      .patch<RestPaymentLine>(`${this.resourceUrl}/${encodeURIComponent(this.getPaymentLineIdentifier(paymentLine))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IPaymentLine> {
    return this.http
      .get<RestPaymentLine>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IPaymentLine[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestPaymentLine[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getPaymentLineIdentifier(paymentLine: Pick<IPaymentLine, 'id'>): number {
    return paymentLine.id;
  }

  comparePaymentLine(o1: Pick<IPaymentLine, 'id'> | null, o2: Pick<IPaymentLine, 'id'> | null): boolean {
    return o1 && o2 ? this.getPaymentLineIdentifier(o1) === this.getPaymentLineIdentifier(o2) : o1 === o2;
  }

  addPaymentLineToCollectionIfMissing<Type extends Pick<IPaymentLine, 'id'>>(
    paymentLineCollection: Type[],
    ...paymentLinesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const paymentLines: Type[] = paymentLinesToCheck.filter(isPresent);
    if (paymentLines.length > 0) {
      const paymentLineCollectionIdentifiers = paymentLineCollection.map(paymentLineItem => this.getPaymentLineIdentifier(paymentLineItem));
      const paymentLinesToAdd = paymentLines.filter(paymentLineItem => {
        const paymentLineIdentifier = this.getPaymentLineIdentifier(paymentLineItem);
        if (paymentLineCollectionIdentifiers.includes(paymentLineIdentifier)) {
          return false;
        }
        paymentLineCollectionIdentifiers.push(paymentLineIdentifier);
        return true;
      });
      return [...paymentLinesToAdd, ...paymentLineCollection];
    }
    return paymentLineCollection;
  }

  protected convertValueFromClient<T extends IPaymentLine | NewPaymentLine | PartialUpdatePaymentLine>(paymentLine: T): RestOf<T> {
    return {
      ...paymentLine,
      lineDate: paymentLine.lineDate?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertResponseFromServer(res: RestPaymentLine): IPaymentLine {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestPaymentLine[]): IPaymentLine[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
