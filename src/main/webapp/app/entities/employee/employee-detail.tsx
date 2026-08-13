import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './employee.reducer';

export const EmployeeDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const employeeEntity = useAppSelector(state => state.employee.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="employeeDetailsHeading">
          <Translate contentKey="projectWorkItemEmployeeApp.employee.detail.title">Employee</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.id}</dd>
          <dt>
            <span id="firstName">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.firstName">First Name</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.firstName}</dd>
          <dt>
            <span id="lastName">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.lastName">Last Name</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.lastName}</dd>
          <dt>
            <span id="email">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.email">Email</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.email}</dd>
          <dt>
            <span id="phoneNumber">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.phoneNumber">Phone Number</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.phoneNumber}</dd>
          <dt>
            <span id="hireDate">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.hireDate">Hire Date</Translate>
            </span>
          </dt>
          <dd>
            {employeeEntity.hireDate ? <TextFormat value={employeeEntity.hireDate} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="salary">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.salary">Salary</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.salary}</dd>
          <dt>
            <span id="active">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.active">Active</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.active ? 'true' : 'false'}</dd>
          <dt>
            <span id="workHours">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.workHours">Work Hours</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.workHours}</dd>
          <dt>
            <span id="techSkillSet">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.techSkillSet">Tech Skill Set</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.techSkillSet}</dd>
          <dt>
            <span id="authSkillSet">
              <Translate contentKey="projectWorkItemEmployeeApp.employee.authSkillSet">Auth Skill Set</Translate>
            </span>
          </dt>
          <dd>{employeeEntity.authSkillSet}</dd>
          <dt>
            <Translate contentKey="projectWorkItemEmployeeApp.employee.workItem">Work Item</Translate>
          </dt>
          <dd>{employeeEntity.workItem ? employeeEntity.workItem.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/employee" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/employee/${employeeEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default EmployeeDetail;
