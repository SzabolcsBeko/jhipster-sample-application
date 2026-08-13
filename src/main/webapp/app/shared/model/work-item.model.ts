import { IProject } from 'app/shared/model/project.model';

export interface IWorkItem {
  id?: number;
  workItemName?: string | null;
  workHour?: number | null;
  project?: IProject | null;
}

export const defaultValue: Readonly<IWorkItem> = {};
