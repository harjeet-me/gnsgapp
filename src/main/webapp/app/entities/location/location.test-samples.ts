import { ILocation, NewLocation } from './location.model';

export const sampleWithRequiredData: ILocation = {
  id: 12482,
  category: 'SIDE_HALL',
  name: 'pish',
};

export const sampleWithPartialData: ILocation = {
  id: 24285,
  category: 'OTHER',
  name: 'wallaby',
  active: false,
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithFullData: ILocation = {
  id: 22007,
  category: 'HOME',
  name: 'object ack',
  address: '../fake-data/blob/hipster.txt',
  active: true,
  notes: '../fake-data/blob/hipster.txt',
};

export const sampleWithNewData: NewLocation = {
  category: 'MAIN_HALL',
  name: 'utterly plus train',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
