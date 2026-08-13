package com.aerometal.myapp.domain;

import static com.aerometal.myapp.domain.EmployeeTestSamples.*;
import static com.aerometal.myapp.domain.ProjectTestSamples.*;
import static com.aerometal.myapp.domain.WorkItemTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.aerometal.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class WorkItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkItem.class);
        WorkItem workItem1 = getWorkItemSample1();
        WorkItem workItem2 = new WorkItem();
        assertThat(workItem1).isNotEqualTo(workItem2);

        workItem2.setId(workItem1.getId());
        assertThat(workItem1).isEqualTo(workItem2);

        workItem2 = getWorkItemSample2();
        assertThat(workItem1).isNotEqualTo(workItem2);
    }

    @Test
    void employeeTest() {
        WorkItem workItem = getWorkItemRandomSampleGenerator();
        Employee employeeBack = getEmployeeRandomSampleGenerator();

        workItem.addEmployee(employeeBack);
        assertThat(workItem.getEmployees()).containsOnly(employeeBack);
        assertThat(employeeBack.getWorkItem()).isEqualTo(workItem);

        workItem.removeEmployee(employeeBack);
        assertThat(workItem.getEmployees()).doesNotContain(employeeBack);
        assertThat(employeeBack.getWorkItem()).isNull();

        workItem.employees(new HashSet<>(Set.of(employeeBack)));
        assertThat(workItem.getEmployees()).containsOnly(employeeBack);
        assertThat(employeeBack.getWorkItem()).isEqualTo(workItem);

        workItem.setEmployees(new HashSet<>());
        assertThat(workItem.getEmployees()).doesNotContain(employeeBack);
        assertThat(employeeBack.getWorkItem()).isNull();
    }

    @Test
    void projectTest() {
        WorkItem workItem = getWorkItemRandomSampleGenerator();
        Project projectBack = getProjectRandomSampleGenerator();

        workItem.setProject(projectBack);
        assertThat(workItem.getProject()).isEqualTo(projectBack);

        workItem.project(null);
        assertThat(workItem.getProject()).isNull();
    }
}
