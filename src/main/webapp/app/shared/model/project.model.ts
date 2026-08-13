import dayjs from 'dayjs';

export interface IProject {
  id?: number;
  projectName?: string | null;
  projectStatus?: string | null;
  startDate?: dayjs.Dayjs | null;
  dueDate?: dayjs.Dayjs | null;
  totalWorkHours?: number | null;
}

export const defaultValue: Readonly<IProject> = {};
