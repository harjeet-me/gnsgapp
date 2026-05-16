import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { ITaskChecklist, NewTaskChecklist } from '../task-checklist.model';

export type PartialUpdateTaskChecklist = Partial<ITaskChecklist> & Pick<ITaskChecklist, 'id'>;

type RestOf<T extends ITaskChecklist | NewTaskChecklist> = Omit<T, 'dueDate' | 'completedAt' | 'createdDate'> & {
  dueDate?: string | null;
  completedAt?: string | null;
  createdDate?: string | null;
};

export type RestTaskChecklist = RestOf<ITaskChecklist>;

export type NewRestTaskChecklist = RestOf<NewTaskChecklist>;

export type PartialUpdateRestTaskChecklist = RestOf<PartialUpdateTaskChecklist>;

@Injectable()
export class TaskChecklistsService {
  readonly taskChecklistsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly taskChecklistsResource = httpResource<RestTaskChecklist[]>(() => {
    const params = this.taskChecklistsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of taskChecklist that have been fetched. It is updated when the taskChecklistsResource emits a new value.
   * In case of error while fetching the taskChecklists, the signal is set to an empty array.
   */
  readonly taskChecklists = computed(() =>
    (this.taskChecklistsResource.hasValue() ? this.taskChecklistsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly applicationConfigService = inject(ApplicationConfigService);
  protected readonly resourceUrl = this.applicationConfigService.getEndpointFor('api/task-checklists');

  protected convertValueFromServer(restTaskChecklist: RestTaskChecklist): ITaskChecklist {
    return {
      ...restTaskChecklist,
      dueDate: restTaskChecklist.dueDate ? dayjs(restTaskChecklist.dueDate) : undefined,
      completedAt: restTaskChecklist.completedAt ? dayjs(restTaskChecklist.completedAt) : undefined,
      createdDate: restTaskChecklist.createdDate ? dayjs(restTaskChecklist.createdDate) : undefined,
    };
  }
}

@Injectable({ providedIn: 'root' })
export class TaskChecklistService extends TaskChecklistsService {
  protected readonly http = inject(HttpClient);

  create(taskChecklist: NewTaskChecklist): Observable<ITaskChecklist> {
    const copy = this.convertValueFromClient(taskChecklist);
    return this.http.post<RestTaskChecklist>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(taskChecklist: ITaskChecklist): Observable<ITaskChecklist> {
    const copy = this.convertValueFromClient(taskChecklist);
    return this.http
      .put<RestTaskChecklist>(`${this.resourceUrl}/${encodeURIComponent(this.getTaskChecklistIdentifier(taskChecklist))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(taskChecklist: PartialUpdateTaskChecklist): Observable<ITaskChecklist> {
    const copy = this.convertValueFromClient(taskChecklist);
    return this.http
      .patch<RestTaskChecklist>(`${this.resourceUrl}/${encodeURIComponent(this.getTaskChecklistIdentifier(taskChecklist))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ITaskChecklist> {
    return this.http
      .get<RestTaskChecklist>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ITaskChecklist[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestTaskChecklist[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getTaskChecklistIdentifier(taskChecklist: Pick<ITaskChecklist, 'id'>): number {
    return taskChecklist.id;
  }

  compareTaskChecklist(o1: Pick<ITaskChecklist, 'id'> | null, o2: Pick<ITaskChecklist, 'id'> | null): boolean {
    return o1 && o2 ? this.getTaskChecklistIdentifier(o1) === this.getTaskChecklistIdentifier(o2) : o1 === o2;
  }

  addTaskChecklistToCollectionIfMissing<Type extends Pick<ITaskChecklist, 'id'>>(
    taskChecklistCollection: Type[],
    ...taskChecklistsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const taskChecklists: Type[] = taskChecklistsToCheck.filter(isPresent);
    if (taskChecklists.length > 0) {
      const taskChecklistCollectionIdentifiers = taskChecklistCollection.map(taskChecklistItem =>
        this.getTaskChecklistIdentifier(taskChecklistItem),
      );
      const taskChecklistsToAdd = taskChecklists.filter(taskChecklistItem => {
        const taskChecklistIdentifier = this.getTaskChecklistIdentifier(taskChecklistItem);
        if (taskChecklistCollectionIdentifiers.includes(taskChecklistIdentifier)) {
          return false;
        }
        taskChecklistCollectionIdentifiers.push(taskChecklistIdentifier);
        return true;
      });
      return [...taskChecklistsToAdd, ...taskChecklistCollection];
    }
    return taskChecklistCollection;
  }

  protected convertValueFromClient<T extends ITaskChecklist | NewTaskChecklist | PartialUpdateTaskChecklist>(taskChecklist: T): RestOf<T> {
    return {
      ...taskChecklist,
      dueDate: taskChecklist.dueDate?.format(DATE_FORMAT) ?? null,
      completedAt: taskChecklist.completedAt?.toJSON() ?? null,
      createdDate: taskChecklist.createdDate?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestTaskChecklist): ITaskChecklist {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestTaskChecklist[]): ITaskChecklist[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}
