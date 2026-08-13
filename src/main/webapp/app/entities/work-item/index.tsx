import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import WorkItem from './work-item';
import WorkItemDeleteDialog from './work-item-delete-dialog';
import WorkItemDetail from './work-item-detail';
import WorkItemUpdate from './work-item-update';

const WorkItemRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<WorkItem />} />
    <Route path="new" element={<WorkItemUpdate />} />
    <Route path=":id">
      <Route index element={<WorkItemDetail />} />
      <Route path="edit" element={<WorkItemUpdate />} />
      <Route path="delete" element={<WorkItemDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default WorkItemRoutes;
