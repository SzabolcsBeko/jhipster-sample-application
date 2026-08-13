import dayjs from 'dayjs';

import { InspectorSkill } from 'app/shared/model/enumerations/inspector-skill.model';
import { TechnicalSkill } from 'app/shared/model/enumerations/technical-skill.model';
import { IWorkItem } from 'app/shared/model/work-item.model';

export interface IEmployee {
  id?: number;
  firstName?: string | null;
  lastName?: string | null;
  email?: string | null;
  phoneNumber?: string | null;
  hireDate?: dayjs.Dayjs | null;
  salary?: number | null;
  active?: boolean | null;
  workHours?: number | null;
  techSkillSet?: keyof typeof TechnicalSkill | null;
  authSkillSet?: keyof typeof InspectorSkill | null;
  workItem?: IWorkItem | null;
}

export const defaultValue: Readonly<IEmployee> = {
  active: false,
};
