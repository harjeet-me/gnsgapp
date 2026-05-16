import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IProgramDefinition, NewProgramDefinition } from '../program-definition.model';

export type PartialUpdateProgramDefinition = Partial<IProgramDefinition> & Pick<IProgramDefinition, 'id'>;

@Injectable()
export class ProgramDefinitionsService {
  readonly programDefinitionsParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly programDefinitionsResource = httpResource<IProgramDefinition[]>(() => {
    const params = this.programDefinitionsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of programDefinition that have been fetched. It is updated when the programDefinitionsResource emits a new value.
   * In case of error while fetching the programDefinitions, the signal is set to an empty array.
   */
  readonly programDefinitions = computed(() => (this.programDefinitionsResource.hasValue() ? this.programDefinitionsResource.value() : []));
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/program-definitions');
}

@Injectable({ providedIn: 'root' })
export class ProgramDefinitionService extends ProgramDefinitionsService {
  protected readonly http = inject(HttpClient);

  create(programDefinition: NewProgramDefinition): Observable<IProgramDefinition> {
    return this.http.post<IProgramDefinition>(this.resourceUrl, programDefinition);
  }

  update(programDefinition: IProgramDefinition): Observable<IProgramDefinition> {
    return this.http.put<IProgramDefinition>(
      `${this.resourceUrl}/${encodeURIComponent(this.getProgramDefinitionIdentifier(programDefinition))}`,
      programDefinition,
    );
  }

  partialUpdate(programDefinition: PartialUpdateProgramDefinition): Observable<IProgramDefinition> {
    return this.http.patch<IProgramDefinition>(
      `${this.resourceUrl}/${encodeURIComponent(this.getProgramDefinitionIdentifier(programDefinition))}`,
      programDefinition,
    );
  }

  find(id: number): Observable<IProgramDefinition> {
    return this.http.get<IProgramDefinition>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  query(req?: any): Observable<HttpResponse<IProgramDefinition[]>> {
    const options = createRequestOption(req);
    return this.http.get<IProgramDefinition[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getProgramDefinitionIdentifier(programDefinition: Pick<IProgramDefinition, 'id'>): number {
    return programDefinition.id;
  }

  compareProgramDefinition(o1: Pick<IProgramDefinition, 'id'> | null, o2: Pick<IProgramDefinition, 'id'> | null): boolean {
    return o1 && o2 ? this.getProgramDefinitionIdentifier(o1) === this.getProgramDefinitionIdentifier(o2) : o1 === o2;
  }

  addProgramDefinitionToCollectionIfMissing<Type extends Pick<IProgramDefinition, 'id'>>(
    programDefinitionCollection: Type[],
    ...programDefinitionsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const programDefinitions: Type[] = programDefinitionsToCheck.filter(isPresent);
    if (programDefinitions.length > 0) {
      const programDefinitionCollectionIdentifiers = programDefinitionCollection.map(programDefinitionItem =>
        this.getProgramDefinitionIdentifier(programDefinitionItem),
      );
      const programDefinitionsToAdd = programDefinitions.filter(programDefinitionItem => {
        const programDefinitionIdentifier = this.getProgramDefinitionIdentifier(programDefinitionItem);
        if (programDefinitionCollectionIdentifiers.includes(programDefinitionIdentifier)) {
          return false;
        }
        programDefinitionCollectionIdentifiers.push(programDefinitionIdentifier);
        return true;
      });
      return [...programDefinitionsToAdd, ...programDefinitionCollection];
    }
    return programDefinitionCollection;
  }
}
