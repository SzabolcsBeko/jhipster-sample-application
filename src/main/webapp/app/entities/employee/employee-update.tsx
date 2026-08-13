import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getWorkItems } from 'app/entities/work-item/work-item.reducer';
import { InspectorSkill } from 'app/shared/model/enumerations/inspector-skill.model';
import { TechnicalSkill } from 'app/shared/model/enumerations/technical-skill.model';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './employee.reducer';

export const EmployeeUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const workItems = useAppSelector(state => state.workItem.entities);
  const employeeEntity = useAppSelector(state => state.employee.entity);
  const loading = useAppSelector(state => state.employee.loading);
  const updating = useAppSelector(state => state.employee.updating);
  const updateSuccess = useAppSelector(state => state.employee.updateSuccess);
  const technicalSkillValues = Object.keys(TechnicalSkill);
  const inspectorSkillValues = Object.keys(InspectorSkill);

  const handleClose = () => {
    navigate('/employee');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getWorkItems({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }
    values.hireDate = convertDateTimeToServer(values.hireDate);
    if (values.salary !== undefined && typeof values.salary !== 'number') {
      values.salary = Number(values.salary);
    }
    if (values.workHours !== undefined && typeof values.workHours !== 'number') {
      values.workHours = Number(values.workHours);
    }

    const entity = {
      ...employeeEntity,
      ...values,
      workItem: workItems.find(it => it.id.toString() === values.workItem?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {
          hireDate: displayDefaultDateTime(),
        }
      : {
          techSkillSet: 'ENGINE_COMPONENT_REPAIRER',
          authSkillSet: 'PROCESS_AUTHORIZER',
          ...employeeEntity,
          hireDate: convertDateTimeFromServer(employeeEntity.hireDate),
          workItem: employeeEntity?.workItem?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="projectWorkItemEmployeeApp.employee.home.createOrEditLabel" data-cy="EmployeeCreateUpdateHeading">
            <Translate contentKey="projectWorkItemEmployeeApp.employee.home.createOrEditLabel">Create or edit a Employee</Translate>
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField
                  name="id"
                  required
                  readOnly
                  id="employee-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.firstName')}
                id="employee-firstName"
                name="firstName"
                data-cy="firstName"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.lastName')}
                id="employee-lastName"
                name="lastName"
                data-cy="lastName"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.email')}
                id="employee-email"
                name="email"
                data-cy="email"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.phoneNumber')}
                id="employee-phoneNumber"
                name="phoneNumber"
                data-cy="phoneNumber"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.hireDate')}
                id="employee-hireDate"
                name="hireDate"
                data-cy="hireDate"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.salary')}
                id="employee-salary"
                name="salary"
                data-cy="salary"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.active')}
                id="employee-active"
                name="active"
                data-cy="active"
                check
                type="checkbox"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.workHours')}
                id="employee-workHours"
                name="workHours"
                data-cy="workHours"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.techSkillSet')}
                id="employee-techSkillSet"
                name="techSkillSet"
                data-cy="techSkillSet"
                type="select"
              >
                {technicalSkillValues.map(technicalSkill => (
                  <option value={technicalSkill} key={technicalSkill}>
                    {translate(`projectWorkItemEmployeeApp.TechnicalSkill.${technicalSkill}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.employee.authSkillSet')}
                id="employee-authSkillSet"
                name="authSkillSet"
                data-cy="authSkillSet"
                type="select"
              >
                {inspectorSkillValues.map(inspectorSkill => (
                  <option value={inspectorSkill} key={inspectorSkill}>
                    {translate(`projectWorkItemEmployeeApp.InspectorSkill.${inspectorSkill}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                id="employee-workItem"
                name="workItem"
                data-cy="workItem"
                label={translate('projectWorkItemEmployeeApp.employee.workItem')}
                type="select"
              >
                <option value="" key="0" />
                {workItems
                  ? workItems.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/employee" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">
                  <Translate contentKey="entity.action.back">Back</Translate>
                </span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp;
                <Translate contentKey="entity.action.save">Save</Translate>
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default EmployeeUpdate;
