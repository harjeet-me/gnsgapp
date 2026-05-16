import { IProgramDefinition, NewProgramDefinition } from './program-definition.model';

export const sampleWithRequiredData: IProgramDefinition = {
  id: 21850,
  category: 'KIRTAN',
  nameEnglish: 'growing magnificent',
};

export const sampleWithPartialData: IProgramDefinition = {
  id: 19497,
  category: 'SEHAJ_PATH_BHOG',
  nameEnglish: 'continually',
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: IProgramDefinition = {
  id: 29262,
  category: 'AKHAND_PATH',
  nameEnglish: 'quarrelsomely boo than',
  namePunjabi: 'paltry snow',
  defaultDurationMinutes: 9188,
  defaultRate: 31321.77,
  active: false,
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewProgramDefinition = {
  category: 'AKHAND_PATH',
  nameEnglish: 'statement around',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
