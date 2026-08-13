import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './project.reducer';

export const ProjectDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const projectEntity = useAppSelector(state => state.project.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="projectDetailsHeading">
          <Translate contentKey="projectWorkItemEmployeeApp.project.detail.title">Project</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{projectEntity.id}</dd>
          <dt>
            <span id="projectName">
              <Translate contentKey="projectWorkItemEmployeeApp.project.projectName">Project Name</Translate>
            </span>
          </dt>
          <dd>{projectEntity.projectName}</dd>
          <dt>
            <span id="projectStatus">
              <Translate contentKey="projectWorkItemEmployeeApp.project.projectStatus">Project Status</Translate>
            </span>
          </dt>
          <dd>{projectEntity.projectStatus}</dd>
          <dt>
            <span id="startDate">
              <Translate contentKey="projectWorkItemEmployeeApp.project.startDate">Start Date</Translate>
            </span>
          </dt>
          <dd>
            {projectEntity.startDate ? <TextFormat value={projectEntity.startDate} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="dueDate">
              <Translate contentKey="projectWorkItemEmployeeApp.project.dueDate">Due Date</Translate>
            </span>
          </dt>
          <dd>{projectEntity.dueDate ? <TextFormat value={projectEntity.dueDate} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="totalWorkHours">
              <Translate contentKey="projectWorkItemEmployeeApp.project.totalWorkHours">Total Work Hours</Translate>
            </span>
          </dt>
          <dd>{projectEntity.totalWorkHours}</dd>
        </dl>
        <Button as={Link as any} to="/project" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/project/${projectEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ProjectDetail;
