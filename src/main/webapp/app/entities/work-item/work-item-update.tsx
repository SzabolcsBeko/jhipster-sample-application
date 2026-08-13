import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getProjects } from 'app/entities/project/project.reducer';

import { createEntity, getEntity, reset, updateEntity } from './work-item.reducer';

export const WorkItemUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const projects = useAppSelector(state => state.project.entities);
  const workItemEntity = useAppSelector(state => state.workItem.entity);
  const loading = useAppSelector(state => state.workItem.loading);
  const updating = useAppSelector(state => state.workItem.updating);
  const updateSuccess = useAppSelector(state => state.workItem.updateSuccess);

  const handleClose = () => {
    navigate('/work-item');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getProjects({}));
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
    if (values.workHour !== undefined && typeof values.workHour !== 'number') {
      values.workHour = Number(values.workHour);
    }

    const entity = {
      ...workItemEntity,
      ...values,
      project: projects.find(it => it.id.toString() === values.project?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          ...workItemEntity,
          project: workItemEntity?.project?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="projectWorkItemEmployeeApp.workItem.home.createOrEditLabel" data-cy="WorkItemCreateUpdateHeading">
            <Translate contentKey="projectWorkItemEmployeeApp.workItem.home.createOrEditLabel">Create or edit a WorkItem</Translate>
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
                  id="work-item-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.workItem.workItemName')}
                id="work-item-workItemName"
                name="workItemName"
                data-cy="workItemName"
                type="text"
              />
              <ValidatedField
                label={translate('projectWorkItemEmployeeApp.workItem.workHour')}
                id="work-item-workHour"
                name="workHour"
                data-cy="workHour"
                type="text"
              />
              <ValidatedField
                id="work-item-project"
                name="project"
                data-cy="project"
                label={translate('projectWorkItemEmployeeApp.workItem.project')}
                type="select"
              >
                <option value="" key="0" />
                {projects
                  ? projects.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/work-item" replace variant="info">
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

export default WorkItemUpdate;
