import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IDonationReceipt, NewDonationReceipt } from '../donation-receipt.model';

export type PartialUpdateDonationReceipt = Partial<IDonationReceipt> & Pick<IDonationReceipt, 'id'>;

type RestOf<T extends IDonationReceipt | NewDonationReceipt> = Omit<T, 'donationDate' | 'emailedAt' | 'createdDate'> & {
  donationDate?: string | null;
  emailedAt?: string | null;
  createdDate?: string | null;
};

export type RestDonationReceipt = RestOf<IDonationReceipt>;

export type NewRestDonationReceipt = RestOf<NewDonationReceipt>;

export type PartialUpdateRestDonationReceipt = RestOf<PartialUpdateDonationReceipt>;

@Injectable()
export class DonationReceiptsService {
  readonly donationReceiptsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly donationReceiptsResource = httpResource<RestDonationReceipt[]>(() => {
    const params = this.donationReceiptsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of donationReceipt that have been fetched. It is updated when the donationReceiptsResource emits a new value.
   * In case of error while fetching the donationReceipts, the signal is set to an empty array.
   */
  readonly donationReceipts = computed(() =>
    (this.donationReceiptsResource.hasValue() ? this.donationReceiptsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/donation-receipts');

  protected convertValueFromServer(restDonationReceipt: RestDonationReceipt): IDonationReceipt {
    return {
      ...restDonationReceipt,
      donationDate: restDonationReceipt.donationDate ? dayjs(restDonationReceipt.donationDate) : undefined,
      emailedAt: restDonationReceipt.emailedAt ? dayjs(restDonationReceipt.emailedAt) : undefined,
      createdDate: restDonationReceipt.createdDate ? dayjs(restDonationReceipt.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class DonationReceiptService extends DonationReceiptsService {
  protected readonly http = inject(HttpClient);

  create(donationReceipt: NewDonationReceipt): Observable<IDonationReceipt> {
    const copy = this.convertValueFromClient(donationReceipt);
    return this.http.post<RestDonationReceipt>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(donationReceipt: IDonationReceipt): Observable<IDonationReceipt> {
    const copy = this.convertValueFromClient(donationReceipt);
    return this.http
      .put<RestDonationReceipt>(`${this.resourceUrl}/${encodeURIComponent(this.getDonationReceiptIdentifier(donationReceipt))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(donationReceipt: PartialUpdateDonationReceipt): Observable<IDonationReceipt> {
    const copy = this.convertValueFromClient(donationReceipt);
    return this.http
      .patch<RestDonationReceipt>(`${this.resourceUrl}/${encodeURIComponent(this.getDonationReceiptIdentifier(donationReceipt))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IDonationReceipt> {
    return this.http
      .get<RestDonationReceipt>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IDonationReceipt[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestDonationReceipt[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getDonationReceiptIdentifier(donationReceipt: Pick<IDonationReceipt, 'id'>): number {
    return donationReceipt.id;
  }

  compareDonationReceipt(o1: Pick<IDonationReceipt, 'id'> | null, o2: Pick<IDonationReceipt, 'id'> | null): boolean {
    return o1 && o2 ? this.getDonationReceiptIdentifier(o1) === this.getDonationReceiptIdentifier(o2) : o1 === o2;
  }

  addDonationReceiptToCollectionIfMissing<Type extends Pick<IDonationReceipt, 'id'>>(
    donationReceiptCollection: Type[],
    ...donationReceiptsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const donationReceipts: Type[] = donationReceiptsToCheck.filter(isPresent);
    if (donationReceipts.length > 0) {
      const donationReceiptCollectionIdentifiers = donationReceiptCollection.map(donationReceiptItem =>
        this.getDonationReceiptIdentifier(donationReceiptItem),
      );
      const donationReceiptsToAdd = donationReceipts.filter(donationReceiptItem => {
        const donationReceiptIdentifier = this.getDonationReceiptIdentifier(donationReceiptItem);
        if (donationReceiptCollectionIdentifiers.includes(donationReceiptIdentifier)) {
          return false;
        }
        donationReceiptCollectionIdentifiers.push(donationReceiptIdentifier);
        return true;
      });
      return [...donationReceiptsToAdd, ...donationReceiptCollection];
    }
    return donationReceiptCollection;
  }

  protected convertValueFromClient<T extends IDonationReceipt | NewDonationReceipt | PartialUpdateDonationReceipt>(
    donationReceipt: T,
  ): RestOf<T> {
    return {
      ...donationReceipt,
      donationDate: donationReceipt.donationDate?.format(DATE_FORMAT) ?? null,
      emailedAt: donationReceipt.emailedAt?.toJSON() ?? null,
      createdDate: donationReceipt.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestDonationReceipt): IDonationReceipt {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestDonationReceipt[]): IDonationReceipt[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
