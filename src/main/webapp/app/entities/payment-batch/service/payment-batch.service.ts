import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IPaymentBatch, NewPaymentBatch } from '../payment-batch.model';

export type PartialUpdatePaymentBatch = Partial<IPaymentBatch> & Pick<IPaymentBatch, 'id'>;

type RestOf<T extends IPaymentBatch | NewPaymentBatch> = Omit<
  T,
  'periodStartDate' | 'periodEndDate' | 'approvedDate' | 'paidDate' | 'createdDate' | 'lastModifiedDate'
> & {
  periodStartDate?: string | null;
  periodEndDate?: string | null;
  approvedDate?: string | null;
  paidDate?: string | null;
  createdDate?: string | null;
  lastModifiedDate?: string | null;
};

export type RestPaymentBatch = RestOf<IPaymentBatch>;

export type NewRestPaymentBatch = RestOf<NewPaymentBatch>;

export type PartialUpdateRestPaymentBatch = RestOf<PartialUpdatePaymentBatch>;

@Injectable()
export class PaymentBatchesService {
  readonly paymentBatchesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly paymentBatchesResource = httpResource<RestPaymentBatch[]>(() => {
    const params = this.paymentBatchesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of paymentBatch that have been fetched. It is updated when the paymentBatchesResource emits a new value.
   * In case of error while fetching the paymentBatches, the signal is set to an empty array.
   */
  readonly paymentBatches = computed(() =>
    (this.paymentBatchesResource.hasValue() ? this.paymentBatchesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/payment-batches');

  protected convertValueFromServer(restPaymentBatch: RestPaymentBatch): IPaymentBatch {
    return {
      ...restPaymentBatch,
      periodStartDate: restPaymentBatch.periodStartDate ? dayjs(restPaymentBatch.periodStartDate) : undefined,
      periodEndDate: restPaymentBatch.periodEndDate ? dayjs(restPaymentBatch.periodEndDate) : undefined,
      approvedDate: restPaymentBatch.approvedDate ? dayjs(restPaymentBatch.approvedDate) : undefined,
      paidDate: restPaymentBatch.paidDate ? dayjs(restPaymentBatch.paidDate) : undefined,
      createdDate: restPaymentBatch.createdDate ? dayjs(restPaymentBatch.createdDate) : undefined,
      lastModifiedDate: restPaymentBatch.lastModifiedDate ? dayjs(restPaymentBatch.lastModifiedDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class PaymentBatchService extends PaymentBatchesService {
  protected readonly http = inject(HttpClient);

  create(paymentBatch: NewPaymentBatch): Observable<IPaymentBatch> {
    const copy = this.convertValueFromClient(paymentBatch);
    return this.http.post<RestPaymentBatch>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(paymentBatch: IPaymentBatch): Observable<IPaymentBatch> {
    const copy = this.convertValueFromClient(paymentBatch);
    return this.http
      .put<RestPaymentBatch>(`${this.resourceUrl}/${encodeURIComponent(this.getPaymentBatchIdentifier(paymentBatch))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(paymentBatch: PartialUpdatePaymentBatch): Observable<IPaymentBatch> {
    const copy = this.convertValueFromClient(paymentBatch);
    return this.http
      .patch<RestPaymentBatch>(`${this.resourceUrl}/${encodeURIComponent(this.getPaymentBatchIdentifier(paymentBatch))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IPaymentBatch> {
    return this.http
      .get<RestPaymentBatch>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IPaymentBatch[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestPaymentBatch[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getPaymentBatchIdentifier(paymentBatch: Pick<IPaymentBatch, 'id'>): number {
    return paymentBatch.id;
  }

  comparePaymentBatch(o1: Pick<IPaymentBatch, 'id'> | null, o2: Pick<IPaymentBatch, 'id'> | null): boolean {
    return o1 && o2 ? this.getPaymentBatchIdentifier(o1) === this.getPaymentBatchIdentifier(o2) : o1 === o2;
  }

  addPaymentBatchToCollectionIfMissing<Type extends Pick<IPaymentBatch, 'id'>>(
    paymentBatchCollection: Type[],
    ...paymentBatchesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const paymentBatches: Type[] = paymentBatchesToCheck.filter(isPresent);
    if (paymentBatches.length > 0) {
      const paymentBatchCollectionIdentifiers = paymentBatchCollection.map(paymentBatchItem =>
        this.getPaymentBatchIdentifier(paymentBatchItem),
      );
      const paymentBatchesToAdd = paymentBatches.filter(paymentBatchItem => {
        const paymentBatchIdentifier = this.getPaymentBatchIdentifier(paymentBatchItem);
        if (paymentBatchCollectionIdentifiers.includes(paymentBatchIdentifier)) {
          return false;
        }
        paymentBatchCollectionIdentifiers.push(paymentBatchIdentifier);
        return true;
      });
      return [...paymentBatchesToAdd, ...paymentBatchCollection];
    }
    return paymentBatchCollection;
  }

  protected convertValueFromClient<T extends IPaymentBatch | NewPaymentBatch | PartialUpdatePaymentBatch>(paymentBatch: T): RestOf<T> {
    return {
      ...paymentBatch,
      periodStartDate: paymentBatch.periodStartDate?.format(DATE_FORMAT) ?? null,
      periodEndDate: paymentBatch.periodEndDate?.format(DATE_FORMAT) ?? null,
      approvedDate: paymentBatch.approvedDate?.toJSON() ?? null,
      paidDate: paymentBatch.paidDate?.toJSON() ?? null,
      createdDate: paymentBatch.createdDate?.toJSON() ?? null,
      lastModifiedDate: paymentBatch.lastModifiedDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestPaymentBatch): IPaymentBatch {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestPaymentBatch[]): IPaymentBatch[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
