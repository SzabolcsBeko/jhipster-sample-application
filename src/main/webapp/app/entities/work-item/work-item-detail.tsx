import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './work-item.reducer';

export const WorkItemDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const workItemEntity = useAppSelector(state => state.workItem.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="workItemDetailsHeading">
          <Translate contentKey="projectWorkItemEmployeeApp.workItem.detail.title">WorkItem</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{workItemEntity.id}</dd>
          <dt>
            <span id="workItemName">
              <Translate contentKey="projectWorkItemEmployeeApp.workItem.workItemName">Work Item Name</Translate>
            </span>
          </dt>
          <dd>{workItemEntity.workItemName}</dd>
          <dt>
            <span id="workHour">
              <Translate contentKey="projectWorkItemEmployeeApp.workItem.workHour">Work Hour</Translate>
            </span>
          </dt>
          <dd>{workItemEntity.workHour}</dd>
          <dt>
            <Translate contentKey="projectWorkItemEmployeeApp.workItem.project">Project</Translate>
          </dt>
          <dd>{workItemEntity.project ? workItemEntity.project.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/work-item" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/work-item/${workItemEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default WorkItemDetail;
