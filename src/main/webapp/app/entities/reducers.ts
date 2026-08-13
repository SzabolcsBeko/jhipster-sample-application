import employee from 'app/entities/employee/employee.reducer';
import project from 'app/entities/project/project.reducer';
import workItem from 'app/entities/work-item/work-item.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  employee,
  project,
  workItem,
  // jhipster-needle-add-reducer-combine - JHipster will add reducer here
};

export default entitiesReducers;
