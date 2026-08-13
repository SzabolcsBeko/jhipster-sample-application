package com.aerometal.myapp.domain;

import static com.aerometal.myapp.domain.EmployeeTestSamples.*;
import static com.aerometal.myapp.domain.WorkItemTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.aerometal.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EmployeeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Employee.class);
        Employee employee1 = getEmployeeSample1();
        Employee employee2 = new Employee();
        assertThat(employee1).isNotEqualTo(employee2);

        employee2.setId(employee1.getId());
        assertThat(employee1).isEqualTo(employee2);

        employee2 = getEmployeeSample2();
        assertThat(employee1).isNotEqualTo(employee2);
    }

    @Test
    void workItemTest() {
        Employee employee = getEmployeeRandomSampleGenerator();
        WorkItem workItemBack = getWorkItemRandomSampleGenerator();

        employee.setWorkItem(workItemBack);
        assertThat(employee.getWorkItem()).isEqualTo(workItemBack);

        employee.workItem(null);
        assertThat(employee.getWorkItem()).isNull();
    }
}
